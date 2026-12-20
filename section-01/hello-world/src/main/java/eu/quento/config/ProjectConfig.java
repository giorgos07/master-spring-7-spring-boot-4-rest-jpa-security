package eu.quento.config;

import eu.quento.beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Spring @Configuration annotation is part of the spring core framework.
// Spring Configuration annotation indicates that the class has @Bean definition
// methods. So Spring container can process the class and generate Spring Beans
// to be used in the application.
@Configuration
public class ProjectConfig {
    // @Bean annotation, which let Spring know that it needs to call
    // this method when it initializes its context and adds the returned
    // value to the context.
    @Bean
    public Vehicle vehicle() {
        var vehicle = new Vehicle();
        vehicle.setName("Tesla");

        return vehicle;
    }

    @Bean
    public String hello() {
        return "Hello World";
    }

    @Bean
    public Integer luckyNumber() {
        return 7;
    }
}
