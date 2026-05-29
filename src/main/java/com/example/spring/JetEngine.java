package com.example.spring;

import org.springframework.stereotype.Component;

@Component
public class JetEngine implements Engine{
    @Override
    public String getEngineDetail() {
        return "Jet Engine gives good mileage";
    }
}
