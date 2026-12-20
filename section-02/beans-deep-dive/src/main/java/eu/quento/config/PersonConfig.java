package eu.quento.config;

import eu.quento.beans.Person;
import eu.quento.beans.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PersonConfig {

    @Bean
    public Person getPerson(Vehicle vehicle) {
        var person = new Person();
        person.setFirstName("John");
        person.setVehicle(vehicle);

        return person;
    }
}
