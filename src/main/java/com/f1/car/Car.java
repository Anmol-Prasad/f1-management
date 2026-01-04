package com.f1.car;

import com.f1.engine.Engine;
import com.f1.strategy.RaceStrategy;

public interface Car {
    String getModel();
    Engine getEngine();
    RaceStrategy getStrategy();
    void drive();
}
