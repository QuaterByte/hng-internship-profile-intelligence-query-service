package com.hng.internship.profile_intelligence.model.helper;

import com.hng.internship.profile_intelligence.model.Profile;
import org.springframework.data.jpa.domain.Specification;

public class ProfileSpecification {

    public static Specification<Profile> genderPredicate(String gender){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("gender"), gender);

    }

    public static Specification<Profile> minAgePredicate(int age){
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("age"), age);
    }
    public static  Specification<Profile> maxAgePredicate(int age){
        return (root, query, criteriaBuilder) -> criteriaBuilder.lessThanOrEqualTo(root.get("age"), age);
    }

    public static Specification<Profile> ageGroupPredicate(String age_group){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("age_group"), age_group);
    }

    public static Specification<Profile> countryIdPredicate(String country_id){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("country_id"), country_id);
    }

    public static Specification<Profile> minGenderProbabilityPredicate(Double gender_probability){
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("probability"), gender_probability);
    }

    public static Specification<Profile> minCountryProbabilityPredicate(Double country_probability){
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("country_probability"), country_probability);
    }

}
