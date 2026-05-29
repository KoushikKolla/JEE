// Bmw.java
package com.example.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("bmw")
public class Bmw implements Car {

    private Engine engine;

    // Constructor Injection
    @Autowired
    public Bmw(@Qualifier("jetEngine")Engine engine) {
        this.engine = engine;
    }

    @Override
    public String getCarDetails() {

        return "BMW Car";
    }

    @Override
    public String getEngineDetail() {

        return engine.getEngineDetail();
    }
}