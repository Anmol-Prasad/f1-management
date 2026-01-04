package com.f1.config;

import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan(basePackages = "com.f1")
@Import({EngineConfig.class, StrategyConfig.class})
@ImportResource("classpath:ExternalConfig.xml")
@PropertySource("classpath:app.properties")
public class AppConfig implements EnvironmentAware {
    private Environment environment;

    @Override
    public void setEnvironment(Environment environment){
        this.environment = environment;
        System.out.println(">> team.name from Environment = "
                + environment.getProperty("team.name"));
    }

}
