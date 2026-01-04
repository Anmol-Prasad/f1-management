package com.f1.car;

import com.f1.driver.Driver;
import com.f1.engine.Engine;
import com.f1.strategy.RaceStrategy;
import com.f1.team.Team;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class F1Car implements Car{
    private final String model = "RB20";
    private final Engine engine;
    private RaceStrategy strategy;
    private Driver driver;
    private Team team;

    @Autowired
    public F1Car(@Qualifier("petrolEngine") Engine engine, RaceStrategy strategy){
        this.engine = engine;
        this.strategy = strategy;
    }

    @Override
    public String getModel(){
        return model;
    }

    @Override
    public Engine getEngine(){
        return engine;
    }

    @Override
    public RaceStrategy getStrategy(){
        return strategy;
    }

    @Override
    public  void drive(){
        System.out.println("[F1 Car] driving" + model + " with engine : " + (engine != null ? engine.getType() : "none"));
        if (strategy != null) {
            System.out.println("[F1Car] Applying strategy: " + strategy.getName());
            strategy.executeStrategy();
        } else {
            System.out.println("[F1Car] No strategy set.");
        }
    }

    public Driver getDriver() {
        return driver;
    }

    @Autowired
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // Didn't use autowired here, because strategy variable has already been populated through Constructor
    // We need to check only one setter should ideally be there for each variable
    public void setStrategy(RaceStrategy strategy) {
        this.strategy = strategy;
    }

    public Team getTeam() {
        return team;
    }

    @Autowired
    public void setTeam(Team team) {
        this.team = team;
    }

    @Override
    public String toString() {
        return "F1Car{" +
                "model='" + model + '\'' +
                ", engine=" + engine +
                ", strategy=" + strategy +
                ", driver=" + driver +
                ", team=" + team +
                '}';
    }
}
