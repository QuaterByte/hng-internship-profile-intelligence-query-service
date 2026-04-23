package com.hng.internship.profile_intelligence.controller;

import com.hng.internship.profile_intelligence.exception.BadQueryException;
import com.hng.internship.profile_intelligence.model.Data;
import com.hng.internship.profile_intelligence.model.Profile;
import com.hng.internship.profile_intelligence.model.helper.ProfileSpecification;
import com.hng.internship.profile_intelligence.parser.Filter;
import com.hng.internship.profile_intelligence.parser.NLParser;
import com.hng.internship.profile_intelligence.repository.ProfileRepository;
import com.hng.internship.profile_intelligence.response.ErrorResponse;
import com.hng.internship.profile_intelligence.response.ProfileResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.JpaSort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(path = "/api/profiles", produces = "application/json")
@CrossOrigin
public class ApiController {

    private final ProfileRepository profileRepository;

    public ApiController(ProfileRepository profileRepository){
        this.profileRepository = profileRepository;
    }

    @GetMapping
    public ResponseEntity<?> getProfileList(@RequestParam(required = false, name = "age_group") String age_group,
                                            @RequestParam(required = false, name = "gender") String gender,
                                            @RequestParam(required = false, name = "country_id") String country_id,
                                            @RequestParam(required = false, name = "sort_by") String sort_by,
                                            @RequestParam(required = false, name = "order") String order,
                                            @RequestParam(required = false, name = "limit") Integer limit,
                                            @RequestParam(required = false, name = "page") Integer page,
                                            @RequestParam(required = false, name = "min_age") Integer min_age,
                                            @RequestParam(required = false, name = "max_age") Integer max_age,
                                            @RequestParam(required = false, name = "min_gender_probability") Double min_gender_probability,
                                            @RequestParam(required = false, name = "min_country_probability") Double min_country_probability){

        List<Specification<Profile>> profileSpecification = new ArrayList<>();


        if(min_age != null && max_age != null && min_age > max_age)
            throw new BadQueryException("malformed query");

        if(limit == null)
            limit = 10;

        else if(limit <= 0)
            return new ResponseEntity<>(new ErrorResponse("error", "Profile not found"), HttpStatus.NOT_FOUND);
        if(limit > 50)
            limit = 50;


        if(page == null)
            page = 0;
        else if(page < 1)
            throw new BadQueryException("invalid query parameter");
        else page = page - 1;

        Sort.Direction order1;
        if(order == null)
            order1 = Enum.valueOf(Sort.Direction.class, "ASC");

        else if(order.equalsIgnoreCase("asc") || order.equalsIgnoreCase("desc"))
            order1 = Enum.valueOf(Sort.Direction.class, order.toUpperCase());
        else
        {
            throw  new BadQueryException("invalid query parameter");
        }


        if(sort_by == null)
            sort_by = "age";
        else if(!(sort_by.equalsIgnoreCase("age") || sort_by.equalsIgnoreCase("created_at") || sort_by.equalsIgnoreCase("gender_probability")))
            throw new BadQueryException("invalid query parameter");

        if(age_group != null)
            profileSpecification.add(ProfileSpecification.ageGroupPredicate(age_group));

        if(country_id != null)
            profileSpecification.add(ProfileSpecification.countryIdPredicate(country_id));

        if(gender != null)
            profileSpecification.add(ProfileSpecification.genderPredicate(gender));

        if(max_age != null)
            profileSpecification.add(ProfileSpecification.maxAgePredicate(max_age));

        if(min_age != null)
            profileSpecification.add(ProfileSpecification.minAgePredicate(min_age));

        if(min_country_probability != null)
            profileSpecification.add(ProfileSpecification.minCountryProbabilityPredicate(min_country_probability));

        if(min_gender_probability != null)
            profileSpecification.add(ProfileSpecification.minGenderProbabilityPredicate(min_gender_probability));

        Page<Profile> profiles;

        sort_by = sortFilter(sort_by);



        if(!profileSpecification.isEmpty()){
           profiles = profileRepository.findAll(Specification.allOf(profileSpecification),
                   PageRequest.of(page, limit, order1,sort_by ));
        }
        else
             profiles = profileRepository.findAll(PageRequest.of(page, limit, order1, sort_by));
        if(profiles.getContent().isEmpty())
            return new ResponseEntity<>(new ErrorResponse("error", "Profile not found"), HttpStatus.NOT_FOUND);

        List<Data> dataList = profilesToData(profiles.getContent());

        return ResponseEntity.ok(new ProfileResponse("success", profiles.getNumber() + 1, profiles.getNumberOfElements(), profiles.getTotalElements(), dataList));

    }

    @GetMapping("/search")
    public ResponseEntity<?> searchByNaturalLanguage(@RequestParam(required = false, name = "q") String search,
                                                     @RequestParam(defaultValue = "1", name = "page") int page,
                                                     @RequestParam(defaultValue = "10") int limit){
        if(search == null || search.trim().isEmpty())
            return ResponseEntity.badRequest().body(new ErrorResponse("error", "Missing or empty parameter"));
        Filter filter;
        try{
            filter = new NLParser().parse(search.toLowerCase());
        } catch (Exception e) {
            return ResponseEntity.unprocessableContent().body(new ErrorResponse("error", "Unable to interpret query"));
        }


        if (limit > 50)
            limit = 50;
        if (page < 1)
            page = 1;

        PageRequest pageable = PageRequest.of(page - 1, limit, Sort.by(Sort.Direction.ASC, "created"));
        List<Specification<Profile>> profileSpecifications = new ArrayList<>();

        if(filter.getMaxAge() != null && filter.getAgeGroup() != null && filter.getMaxAge() < filter.getMinAge())
            throw new BadQueryException("");

        if(filter.getAgeGroup() != null)
            profileSpecifications.add(ProfileSpecification.ageGroupPredicate(filter.getAgeGroup()));
        if(filter.getGender() != null)
            profileSpecifications.add(ProfileSpecification.genderPredicate(filter.getGender()));
        if(filter.getCountryId() != null)
            profileSpecifications.add(ProfileSpecification.countryIdPredicate(filter.getCountryId()));
        if(filter.getMinAge() != null)
            profileSpecifications.add(ProfileSpecification.minAgePredicate(filter.getMinAge()));
        if (filter.getMaxAge() != null)
            profileSpecifications.add(ProfileSpecification.maxAgePredicate(filter.getMaxAge()));

        Page<Profile> profilePage;
        profilePage = profileRepository.findAll(Specification.allOf(profileSpecifications), pageable);
        if(profilePage.getContent().isEmpty())
            return new ResponseEntity<>(new ErrorResponse("error", " Profile not found"), HttpStatus.NOT_FOUND);
        List<Data> data = profilesToData(profilePage.getContent());
        return ResponseEntity.ok(new ProfileResponse("status", profilePage.getNumber() + 1, profilePage.getNumberOfElements(), profilePage.getTotalElements(), data ));


    }





    @ExceptionHandler(BadQueryException.class)
    public ResponseEntity<ErrorResponse> badQuery(){
        return new ResponseEntity<>(new ErrorResponse("error", "Invalid query parameters"), HttpStatus.UNPROCESSABLE_CONTENT);
    }
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> typeMisMatchedException() {
        return  new ResponseEntity<>(new ErrorResponse("error", "Invalid parameter type"), HttpStatus.UNPROCESSABLE_CONTENT);
    }

    private String sortFilter(String sort_by){
        String sort = null;
        if(sort_by.equalsIgnoreCase("age"))
            sort = "age";
        else if(sort_by.equalsIgnoreCase("created_at"))
            sort_by = "created";
        else sort_by = "probability";

        return  sort_by;
    }


    private List<Data> profilesToData(List<Profile> profileList){
        List<Data> dataList = new ArrayList<>();
        for(Profile profile: profileList){
            Data d = new Data();
            d.setId(profile.getId());
            d.setCreated_at(profile.getCreated());
            d.setAge(profile.getAge());
            d.setAge_group(profile.getAge_group());
            d.setName(profile.getName());
            d.setCountry_probability(profile.getCountry_probability());
            d.setGender_probability(profile.getProbability());
            d.setGender(profile.getGender());
            d.setCountry_id(profile.getCountry_id());
            d.setCountry_name(profile.getCountry_name());
            dataList.add(d);
        }

        return dataList;
    }
}
