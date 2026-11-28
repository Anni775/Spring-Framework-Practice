package org.example.student;

import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class Student4 {

    public Student4() {
        System.out.println("Student4 object created");
    }

    @PreDestroy
    public void bean(){
        System.out.println("Bean has been distroyed");
    }

}
