package com.f1.engine;

import org.springframework.stereotype.Component;

@Component("electricEngine")
public class ElectricEngine implements Engine{
    private final int power;

    public ElectricEngine(int power) {
        this.power = power;
    }

    public ElectricEngine(){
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
        System.out.println("[Electric Engine] Whisper-torque :(");
    }

    @Override
    public  void stop(){
        System.out.println("[Electric Engine] Stopping Engine !1");
    }

    @Override
    public String toString() {
        return "ElectricEngine{" +
                "power=" + power +
                '}';
    }
}











