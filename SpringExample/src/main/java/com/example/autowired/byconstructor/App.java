package com.example.autowired.byconstructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main() {

        ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationAutoWiredByConstructor.xml");
        Car myCar = (Car) context.getBean("myCar");
        myCar.displayDetails();
    }
}
