package com.example.spring;

import org.springframework.stereotype.Component;

@Component
public class RocketEngine implements  Engine{
    @Override
    public String getEngineDetail() {
        return "Rocket Engine gives good performance";
    }
}
