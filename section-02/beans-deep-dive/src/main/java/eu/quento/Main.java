package eu.quento;

import eu.quento.beans.*;
import eu.quento.config.*;
import eu.quento.services.WeatherService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        // You can pass another parameter AnotherProjectConfig.class or use the @Import annotation
        // on ProjectConfig.java class.
        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

        // This will raise a NoUniqueBeanDefinitionException unless you use the @Primary annotation in the Bean
        //var vehicle = context.getBean(Vehicle.class);
        var vehicle = context.getBean("audiVehicle", Vehicle.class);
        System.out.print("Vehicle name: " + vehicle.getBrand() + "\n");
        vehicle = context.getBean("teslaVehicle", Vehicle.class);
        System.out.print("Vehicle name: " + vehicle.getBrand() + "\n");
        System.out.print("------------------------------\n");

        var greeting = context.getBean("greeting", String.class);
        System.out.print("Greeting: " + greeting + "\n");
        System.out.print("------------------------------\n");

        var weatherService = context.getBean(WeatherService.class);
        var weatherServiceAlt = context.getBean(WeatherService.class);
        System.out.print(weatherService.getPrediction() + "\n");
        System.out.print("Weather Service 1: " + weatherService.hashCode() + " - Weather Service 2: " + weatherServiceAlt.hashCode() + "\n");
        System.out.print("------------------------------\n");

        var person = context.getBean(Person.class);
        System.out.print("Person's first name is " + person.getFirstName() + "\n");
        System.out.print("Person's vehicle name is " + person.getVehicle().getBrand() + "\n");
        System.out.print("------------------------------\n");

        var car = context.getBean(Car.class);
        System.out.print("Car brand is " + car.getBrand() + " and has " + car.getEngine().getHorsePower() + " HP\n");
        System.out.print("------------------------------\n");

        var coffeeShop = context.getBean(CoffeeShop.class);
        System.out.print("Making coffee: " + coffeeShop.getCoffee().make() + "\n");
        System.out.print("------------------------------\n");

        if (context.containsBean("footballTeam")) {
            var team = context.getBean("footballTeam", FootballTeam.class);
            System.out.print("Football team: " + team.getName() + "\n");
        }

        if (context.containsBean("basketballTeam")) {
            var team = context.getBean("basketballTeam", BasketballTeam.class);
            System.out.print("Basketball team: " + team.getName() + "\n");
        }

        System.out.print("------------------------------\n");

        context.close();
    }
}
