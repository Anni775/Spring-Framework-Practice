package org.example.vehical;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Car {
    @Autowired
    @Qualifier("dieselEngine")
    private Engine engine;

//    public Car(Engine engine) {
//        this.engine = engine;
//    }


    public void startCar() {
        engine.start();
        System.out.println("Car started");
    }
}
