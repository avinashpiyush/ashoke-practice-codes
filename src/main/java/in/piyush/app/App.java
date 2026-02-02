package in.piyush.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.piyush.beans.Car;
import in.piyush.beans.PetrolEngine;


public class App {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("Beans.xml");
       
        Car car = context.getBean(Car.class);
        car.drive();
       
        
    }
}
