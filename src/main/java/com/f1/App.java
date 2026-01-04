package com.f1;

import com.f1.car.F1Car;
import com.f1.config.AppConfig;
import com.f1.driver.Driver;
import com.f1.team.Team;
import com.f1.telemetry.Telemetry;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App
{
    public static void main( String[] args )
    {

        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("\n======= Spring Context Started =======\n");

        // 1. Test Prototype Scope
        F1Car car1 = ctx.getBean(F1Car.class);
        F1Car car2 = ctx.getBean(F1Car.class);

        System.out.println("car1 == car2 : " + (car1 == car2));  // expect FALSE

        // 2. Test Dependency Injection
        System.out.println("\n--- Car 1 Details ---");
        car1.drive();

        System.out.println("\n--- Car 2 Details ---");
        car2.drive();

        // 3. Test Team + PitCrew from XML
        Team team = ctx.getBean(Team.class);
        System.out.println("\nTeam Loaded: " + team);
        System.out.println("PitCrew Loaded via XML: " + team.getPitCrew());

        // 4. Test Telemetry (Lifecycle)
        Telemetry telemetry = ctx.getBean(Telemetry.class);
        telemetry.report("Speed = 315 km/h");

        System.out.println("\n======= Closing Context =======\n");
        ctx.close();  // Must close to trigger @PreDestroy
    }

}

