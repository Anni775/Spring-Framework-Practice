package org.example.student;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
@Lazy
public class Student {
    public Student() {
        System.out.println("Student object created");
    }
}
