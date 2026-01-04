package com.f1.engine;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class PetrolEngine implements Engine{
    private final int power;

    public PetrolEngine(int power) {
        this.power = power;
    }

    public PetrolEngine(){
        this.power = 800;
    }

    @Override
    public int getPower(){
        return power;
    }

    @Override
    public String getType(){
        return "Power";
    }

    @Override
    public void start(){
        System.out.println("[Petrol Engine] started with Benzene roar !!");
    }

    @Override
    public  void stop(){
        System.out.println("[Petrol Engine] Stopping Engine !1");
    }

    @Override
    public String toString() {
        return "PetrolEngine{" +
                "power=" + power +
                '}';
    }
}
