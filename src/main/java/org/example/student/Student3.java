package org.example.student;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Student3 {

    public Student3() {
        System.out.println("Student3 object created");
    }

    @PostConstruct
    public void init() {
        System.out.println("Student3 init method called");
    }
}
