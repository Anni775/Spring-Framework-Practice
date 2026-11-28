package org.example.vehical;


import org.springframework.stereotype.Component;

@Component
public class DieselEngine implements Engine {
    public void start() {
        System.out.println("Diesel Engine started");
    }
}
