package com.f1.telemetry;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

@Component
public class Telemetry {

    public Telemetry() {
    }

    // method intended to be called after bean creation (we'll use @PostConstruct later)
    @PostConstruct
    public void init() {
        System.out.println("[Telemetry] Initializing telemetry systems... connected to sensors.");
    }

    // method intended to be called before bean destruction (we'll use @PreDestroy later)
    @PreDestroy
    public void shutdown() {
        System.out.println("[Telemetry] Shutting down telemetry and flushing buffers.");
    }

    public void report(String sample) {
        System.out.println("[Telemetry] Report: " + sample);
    }

    @Override
    public String toString() {
        return "Telemetry{}";
    }
}
