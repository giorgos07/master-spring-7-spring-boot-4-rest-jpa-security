package eu.quento.beans;

import eu.quento.abstractions.Coffee;
import org.springframework.stereotype.Component;

@Component(value = "espresso")
public class Espresso implements Coffee {

    @Override
    public String make() {
        return "Espresso";
    }
}
