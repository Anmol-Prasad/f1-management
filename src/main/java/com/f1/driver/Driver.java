package com.f1.driver;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Driver {
    @Value("${driver.name}")
    private String name;
    @Value("${driver.country}")
    private String country;
    @Value("${driver.expYears}")
    private int experienceYears;
    @Value("${team.name}")
    private String teamName;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    @Override
    public String toString() {
        return "Driver{" +
                "name='" + name + '\'' +
                ", country='" + country + '\'' +
                ", experienceYears=" + experienceYears +
                ", teamName='" + teamName + '\'' +
                '}';
    }
}
