package eu.quento.beans;

import eu.quento.abstractions.Coffee;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component(value = "cappuccino")
@Primary
public class Cappuccino implements Coffee {

    @Override
    public String make() {
        return "Cappuccino";
    }
}
