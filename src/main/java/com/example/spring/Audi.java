package com.example.spring;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope()
public class Audi implements Car {
    @Autowired
    @Qualifier("jetEngine")
    private Engine engine;
    private String color;
    private float price;

    public Engine getEngine() {
        return engine;
    }

    public void setEngine( Engine engine) {
        this.engine = engine;
    }

    public String getColor() {
        return color;
    }

    @Value("${color}")
    public void setColor(String color) {
        this.color = color;
    }

    public float getPrice() {
        return price;
    }

    @Value("${price}")
    public void setPrice(float price) {
        this.price = price;
    }

    @Override
    public String getCarDetails() {
        return "AUDI";
    }

    @Override
    public String getEngineDetail() {
        return engine.getEngineDetail();
    }

    @PostConstruct
    void myStartUp(){
        System.out.println("Custom init() method");
    }

    @PreDestroy
    void myClosing(){
        System.out.println("Custom destroy() method   ");
    }


}
