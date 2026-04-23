package com.hng.internship.profile_intelligence.parser;

public class Filter {
    private String gender;
    private String ageGroup;
    private String countryId;
    private Integer minAge;
    private Integer maxAge;

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Integer getMaxAge() {
        return maxAge;
    }

    public Integer getMinAge() {
        return minAge;
    }

    public String getAgeGroup() {
        return ageGroup;
    }

    public String getCountryId() {
        return countryId;
    }

    public void setAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
    }

    public void setCountryId(String countryId) {
        this.countryId = countryId;
    }

    public void setMaxAge(Integer maxAge) {
        this.maxAge = maxAge;
    }

    public void setMinAge(Integer minAge) {
        this.minAge = minAge;
    }

}
