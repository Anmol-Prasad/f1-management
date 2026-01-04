package com.f1.config;

import com.f1.strategy.AggressiveStrategy;
import com.f1.strategy.ConservativeStrategy;
import com.f1.strategy.RaceStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class StrategyConfig {
    @Autowired
    private Environment env;

    @Bean
    public RaceStrategy raceStrategy() {

        String strategy = env.getProperty("race.strategy", "aggressive");

        System.out.println(">> Strategy set by properties: " + strategy);

        if (strategy.equalsIgnoreCase("conservative")) {
            return new ConservativeStrategy();
        } else {
            return new AggressiveStrategy();
        }
    }


}
