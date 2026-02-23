package com.amith.calculator.config;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import org.glassfish.jersey.server.ResourceConfig;


@ApplicationPath("/api")
public class AppConfig extends ResourceConfig {
    
    public AppConfig() {
        // Scan all resources & providers
        packages("com.amith.calculator");

        // OR explicit registration (extra safe)
        register(CORSFilter.class);
    }
}
