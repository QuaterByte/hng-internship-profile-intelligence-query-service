package com.hng.internship.profile_intelligence.model;

import com.hng.internship.profile_intelligence.model.helper.UuidV7Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Id;

import java.util.UUID;

public class Data {



    private UUID id;
    private String name;
    private String gender;
    private Double gender_probability;
    private Integer age;
    private String age_group;
    private String country_id;

    private String country_name;
    private Double country_probability;

    private String created_at;

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender_probability(Double gender_probability) {
        this.gender_probability = gender_probability;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setAge_group(String age_group) {
        this.age_group = age_group;
    }

    public void setCountry_id(String country_id) {
        this.country_id = country_id;
    }

    public Double getGender_probability() {
        return gender_probability;
    }

    public String getCountry_id() {
        return country_id;
    }

    public String getAge_group() {
        return age_group;
    }

    public Integer getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCountry_probability(Double country_probability) {
        this.country_probability = country_probability;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Double getCountry_probability() {
        return country_probability;
    }

    public void setCountry_name(String country_name) {
        this.country_name = country_name;
    }

    public String getCountry_name() {
        return country_name;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public void setId(UUID id) {
        this.id = id;
    }
    public Data() {}
}
