package com.f1.strategy;

public class ConservativeStrategy implements RaceStrategy{
    private final String name = "Conservative";

    public ConservativeStrategy() {

    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void executeStrategy() {
        System.out.println("[ConservativeStrategy] Manage tires, reduce risk, ensure podium.");
    }

    @Override
    public String toString() {
        return "ConservativeStrategy{" +
                "name='" + name + '\'' +
                '}';
    }
}
