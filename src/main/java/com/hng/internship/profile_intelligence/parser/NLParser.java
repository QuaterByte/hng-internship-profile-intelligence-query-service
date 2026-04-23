package com.hng.internship.profile_intelligence.parser;

import com.hng.internship.profile_intelligence.exception.MalFormedQueryException;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class NLParser {

    private final Map<String,String> countryMap;

    public NLParser(){
        countryMap = new HashMap<>();

        countryMap.put("nigeria", "NG");
        countryMap.put("ghana", "GH");
        countryMap.put("kenya", "KE");
        countryMap.put("ethiopia", "ET");
        countryMap.put("tanzania", "TZ");
        countryMap.put("uganda", "UG");
        countryMap.put("angola", "AO");
        countryMap.put("south africa", "ZA");
        countryMap.put("cameroon", "CM");
        countryMap.put("senegal", "SN");
        countryMap.put("ivory coast", "CI");
        countryMap.put("cote d'ivoire", "CI");
        countryMap.put("mali", "ML");
        countryMap.put("niger", "NE");
        countryMap.put("burkina faso", "BF");
        countryMap.put("zimbabwe", "ZW");
        countryMap.put("zambia", "ZM");
        countryMap.put("mozambique", "MZ");
        countryMap.put("madagascar", "MG");
        countryMap.put("rwanda", "RW");
        countryMap.put("somalia", "SO");
        countryMap.put("sudan", "SD");
        countryMap.put("egypt", "EG");
        countryMap.put("morocco", "MA");
        countryMap.put("algeria", "DZ");
        countryMap.put("tunisia", "TN");
        countryMap.put("libya", "LY");
        countryMap.put("botswana", "BW");
        countryMap.put("namibia", "NA");
        countryMap.put("malawi", "MW");
        countryMap.put("benin", "BJ");
        countryMap.put("togo", "TG");
        countryMap.put("sierra leone", "SL");
        countryMap.put("liberia", "LR");
        countryMap.put("guinea", "GN");
        countryMap.put("guinea-bissau", "GW");
        countryMap.put("cape verde", "CV");
        countryMap.put("gambia", "GM");
        countryMap.put("mauritania", "MR");
        countryMap.put("eritrea", "ER");
        countryMap.put("djibouti", "DJ");
        countryMap.put("burundi", "BI");
        countryMap.put("gabon", "GA");
        countryMap.put("republic of the congo", "CG");
        countryMap.put("congo", "CG");
        countryMap.put("democratic republic of the congo", "CD");
        countryMap.put("central african republic", "CF");
        countryMap.put("chad", "TD");
        countryMap.put("equatorial guinea", "GQ");
        countryMap.put("sao tome", "ST");
        countryMap.put("comoros", "KM");
        countryMap.put("seychelles", "SC");
        countryMap.put("mauritius", "MU");
        countryMap.put("lesotho", "LS");
        countryMap.put("swaziland", "SZ");
        countryMap.put("eswatini", "SZ");
        countryMap.put("china", "CN");
        countryMap.put("india", "IN");
        countryMap.put("indonesia", "ID");
        countryMap.put("pakistan", "PK");
        countryMap.put("bangladesh", "BD");
        countryMap.put("philippines", "PH");
        countryMap.put("vietnam", "VN");
        countryMap.put("myanmar", "MM");
        countryMap.put("thailand", "TH");
        countryMap.put("malaysia", "MY");
    }

    public Filter parse(String query) {

        String q = query.toLowerCase().trim();
        Filter result = new Filter();
        boolean matched = false;

        boolean hasMale = q.contains("male") || q.contains("males") || q.contains("man") || q.contains("men")
                || q.contains("boy") || q.contains("boys");
        boolean hasFemale = q.contains("female") || q.contains("females") || q.contains("woman") || q.contains("women")
                || q.contains("girl") || q.contains("girls");
        boolean bothGenders = (hasMale && hasFemale) || q.contains("people") || q.contains("persons")
                || q.contains("profiles") || q.contains("users");

        if (!bothGenders) {
            if (hasMale) {
                result.setGender("male");
                matched = true;
            } else if (hasFemale) {
                result.setGender("female");
                matched = true;
            }
        } else if (q.contains("people") || q.contains("persons") || q.contains("profiles") || q.contains("users")) {
            matched = true;
        } else if (hasMale && hasFemale) {
            matched = true;
        }

        Matcher aboveMatcher = Pattern
                .compile("(?:above|over|older than|greater than)\\s+(\\d+)")
                .matcher(q);
        if (aboveMatcher.find()) {
            result.setMinAge(Integer.parseInt(aboveMatcher.group(1)));
            matched = true;
        }

        Matcher belowMatcher = Pattern
                .compile("(?:below|under|younger than|less than)\\s+(\\d+)")
                .matcher(q);
        if (belowMatcher.find()) {
            result.setMaxAge(Integer.parseInt(belowMatcher.group(1)));
            matched = true;
        }

        Matcher betweenMatcher = Pattern
                .compile("between\\s+(\\d+)\\s+and\\s+(\\d+)")
                .matcher(q);
        if (betweenMatcher.find()) {
            result.setMinAge(Integer.parseInt(betweenMatcher.group(1)));
            result.setMaxAge(Integer.parseInt(betweenMatcher.group(2)));
            matched = true;
        }

        if (result.getMinAge() == null && result.getMaxAge() == null) {
            if (q.contains("child") || q.contains("children") || q.contains("kids") || q.contains("kid")) {
                result.setAgeGroup("child");
                matched = true;
            } else if (q.contains("teenager") || q.contains("teenagers") || q.contains("teen") || q.contains("teens")
                    || q.contains("adolescent")) {
                result.setAgeGroup("teenager");
                matched = true;
            } else if (q.contains("adult") || q.contains("adults")) {
                result.setAgeGroup("adult");
                matched = true;
            } else if (q.contains("senior") || q.contains("seniors") || q.contains("elderly")
                    || q.contains("old people")) {
                result.setAgeGroup("senior");
                matched = true;
            }
        }

        if (q.contains("young") && result.getAgeGroup() == null && result.getMinAge() == null) {
            result.setMinAge(16);
            result.setMaxAge(24);
            matched = true;
        }

        Matcher countryMatcher = Pattern
                .compile("(?:from|in)\\s+([a-z][a-z'\\-]+)(?:\\s+(?:above|below|over|under|between|who|with|and|$)|$)")
                .matcher(q);
        if (countryMatcher.find()) {
            String countryToken = countryMatcher.group(1).trim();
            String iso = countryMap.get(countryToken);
            if (iso == null) {
                String normalizedToken = countryToken.replaceAll("[\\s-]+", "");
                for (Map.Entry<String, String> entry : countryMap.entrySet()) {
                    if (entry.getKey().replaceAll("[\\s-]+", "").equals(normalizedToken)) {
                        iso = entry.getValue();
                        break;
                    }
                }
            }
            if (iso != null) {
                result.setCountryId(iso);
                matched = true;
            }
        }

        if (!matched) {;
            throw new MalFormedQueryException("Unable to interpret query: " + query);
        }


        return result;
    }



}
