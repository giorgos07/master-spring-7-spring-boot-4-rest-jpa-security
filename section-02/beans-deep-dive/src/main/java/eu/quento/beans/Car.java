package eu.quento.beans;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car extends Vehicle implements InitializingBean {

    @Autowired
    public Car(Engine engine) {
        this.engine = engine;
    }

    //@Autowired
    private Engine engine;

    public Engine getEngine() {
        return engine;
    }

    //@Autowired
    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        this.brand = "Ford";
    }

    @Override
    public String toString() {
        return this.brand;
    }
}
