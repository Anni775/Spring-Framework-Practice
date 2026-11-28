package org.example;

import org.example.student.Student;
import org.example.student.Student2;
import org.example.student.Student3;
import org.example.student.Student4;
import org.example.vehical.Car;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    public static void main(String[] args) {

     ApplicationContext context = new AnnotationConfigApplicationContext(ConfigApp.class);

//          Car car = context.getBean(Car.class);
//          car.startCar();

//        Student s1 = context.getBean(Student.class);
//        Student s2 = context.getBean(Student.class);
//
//        System.out.println(s1==s2);


//        Student2 s3 = context.getBean(Student2.class);
//        System.out.println(s3.getName());
//        System.out.println(s3.getAge());

//        Student3 s4 = context.getBean(Student3.class);
//        Student3 s5 = context.getBean(Student3.class);

        Student4 s6 = context.getBean(Student4.class);
        ((AnnotationConfigApplicationContext)context).close();








    }
}