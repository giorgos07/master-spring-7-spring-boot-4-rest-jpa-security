package eu.quento;

import eu.quento.beans.Vehicle;
import eu.quento.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

        var vehicle = context.getBean(Vehicle.class);
        //var vehicle = (Vehicle) context.getBean("vehicle");
        System.out.print("Vehicle name: " + vehicle.getName() + "\n");

        var helloMessage = context.getBean(String.class);
        System.out.print("Hello message: " + helloMessage + "\n");

        var luckyNumber = context.getBean(Integer.class);
        System.out.print("Lucky number: " + luckyNumber);
    }
}
