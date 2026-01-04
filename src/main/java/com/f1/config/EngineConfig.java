package com.f1.config;

import com.f1.engine.ElectricEngine;
import com.f1.engine.PetrolEngine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EngineConfig {
    @Bean
    public PetrolEngine petrolEngine(){
        return new PetrolEngine();
    }

    @Bean(name = "electricalEngineBean")
    public ElectricEngine electricEngine(){
        return new ElectricEngine();
    }
}
