package car.example.setter.injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main() {

        ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationSetterInjectionFile.xml");
        Car myCar = (Car) context.getBean("myCar");
        myCar.displayDetails();
    }
}
