package com.hng.internship.profile_intelligence.model;

import com.hng.internship.profile_intelligence.model.helper.ISO8601Formatter;
import com.hng.internship.profile_intelligence.model.helper.UuidV7Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.UUID;

@Entity
public class Profile {

    @Id
    @UuidV7Generated
    private UUID id;
    @Column(unique = true)
    private String name;
    private String gender;
    private Double probability;
    private Integer age;
    private String age_group;
    @Column(length = 2)
    private String country_id;
    private String country_name;
    private Double country_probability;
    private String created;

    public void setCreated_at() {
        this.created = ISO8601Formatter.utc8601ToString();
    }

    public UUID getId() {
        return id;
    }

    public void setProbability(Double probability) {
        this.probability = probability;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setAge_group(String age_group) {
        this.age_group = age_group;
    }

    public String getGender() {
        return gender;
    }

    public void setCountry_probability(Double country_probability) {
        this.country_probability = country_probability;
    }

    public void setCountry_id(String country_id) {
        this.country_id = country_id;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCountry_id() {
        return country_id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge_group() {
        return age_group;
    }

    public String getCreated() {
        return created;
    }

    public String getName() {
        return name;
    }

    public Double getCountry_probability() {
        return country_probability;
    }

    public Double getProbability() {
        return probability;
    }

    public Integer getAge() {
        return age;
    }

    public String getCountry_name() {
        return country_name;
    }

    public void setCountry_name(String country_name) {
        this.country_name = country_name;
    }
}
