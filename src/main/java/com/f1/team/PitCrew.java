package com.f1.team;

public class PitCrew {
    private String teamName;
    private int crewSize;

    public PitCrew(){}

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getCrewSize() {
        return crewSize;
    }

    public void setCrewSize(int crewSize) {
        this.crewSize = crewSize;
    }

    @Override
    public String toString() {
        return "PitCrew{" +
                "teamName='" + teamName + '\'' +
                ", crewSize=" + crewSize +
                '}';
    }
}
