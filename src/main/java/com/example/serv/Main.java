// Main.java
package com.example.serv;

import com.example.spring.Audi;
import com.example.spring.Car;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("beans.xml");

//        Car car = context.getBean("bmw", Car.class);
//        Car car1 = context.getBean("bmw", Car.class);

        Car car2 =context.getBean("audi", Car.class);

//        System.out.println(car.getCarDetails());
//        System.out.println(car.getEngineDetail());
        System.out.println(car2.getCarDetails());
        System.out.println(car2.getEngineDetail());



//        System.out.println(car);
//        System.out.println(car1);
//
//        System.out.println(car2);
//        System.out.println(car3);


        context.close();
    }
}