package com.f1.strategy;

public class AggressiveStrategy implements RaceStrategy{
    private final String name = "Aggressive";

    @Override
    public String getName(){
        return name;
    }

    @Override
    public void executeStrategy(){
        System.out.println("[AggressiveStrategy] Pushing throttle, later pit stops, overtake-first.");
    }

    @Override
    public String toString() {
        return "AggressiveStrategy{" +
                "name='" + name + '\'' +
                '}';
    }
}
