package com.example.autowired.bytype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main() {

        ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationAutoWiredByType.xml");
        Car myCar = (Car) context.getBean("myCar");
        myCar.displayDetails();
    }
}
