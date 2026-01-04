package com.f1.team;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Team {
    @Value("${team.name}")
    private String name;
    @Value("${team.principal:Totto Wolf}")
    private String  principal;
    private PitCrew pitCrew;

    public Team(){};

    public Team(String name, String principal, PitCrew pitCrew) {
        this.name = name;
        this.principal = principal;
        this.pitCrew = pitCrew;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPrincipal() {
        return principal;
    }

    public void setPrincipal(String principal) {
        this.principal = principal;
    }

    public PitCrew getPitCrew() {
        return pitCrew;
    }

    // Setter overridden
    // From constructor injection to setter injection
    @Autowired
    public void setPitCrew(PitCrew pitCrew) {
        this.pitCrew = pitCrew;
    }

    @Override
    public String toString() {
        return "Team{" +
                "name='" + name + '\'' +
                ", principal='" + principal + '\'' +
                ", pitCrew=" + pitCrew +
                '}';
    }
}
