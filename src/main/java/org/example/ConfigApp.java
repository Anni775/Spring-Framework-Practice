package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@PropertySource("application.properties")
@Configuration
@ComponentScan

public class ConfigApp {

//    @Bean
//    public Engine engine(){
//        return new Engine();
//    }

//    @Bean
//    public Car car(Engine engine){
//        return new Car(engine);
//    }
}
