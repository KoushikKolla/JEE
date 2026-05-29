// Nano.java
package com.example.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Nano implements Car {

    private Engine engine;

    // Constructor Injection
    @Autowired
    public Nano(@Qualifier("rocketEngine") Engine engine) {
        this.engine = engine;
    }

    @Override
    public String getCarDetails() {

        return "Nano Car";
    }

    @Override
    public String getEngineDetail() {

        return engine.getEngineDetail();
    }
}