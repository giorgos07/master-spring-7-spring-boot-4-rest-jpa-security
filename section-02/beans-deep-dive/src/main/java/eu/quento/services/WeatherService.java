package eu.quento.services;

import jakarta.annotation.*;
import org.springframework.beans.factory.*;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
@Scope(BeanDefinition.SCOPE_SINGLETON)
@Lazy
public class WeatherService implements InitializingBean, DisposableBean {

    private String cityName;

    public WeatherService() {
        System.out.print("Creating WeatherService object.\n");
    }

    //@PostConstruct
    public void initialize() {
        this.cityName = "Athens";
    }

    //@PreDestroy
    @Override
    public void destroy() {
        System.out.print("Destroying WeatherService object.\n");
    }

    public String getPrediction() {
        var random = new Random();
        double temperature = random.nextDouble(-10, 35);

        return String.format("Temperature in %s is now %.2f degrees Celsius.", this.cityName, temperature);
    }

    @Override
    public void afterPropertiesSet() {
        this.cityName = "Vienna";
    }
}
