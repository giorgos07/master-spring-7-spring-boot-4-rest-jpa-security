package eu.quento.config;

import eu.quento.beans.Vehicle;
import org.springframework.context.annotation.*;

@Configuration
@Import({AnotherProjectConfig.class, PersonConfig.class, TeamBeanRegistrar.class})
@ComponentScan(basePackages = {"eu.quento.services", "eu.quento.beans"})
public class ProjectConfig {

    @Bean(name = "teslaVehicle")
    @Description("This is a bean containing a Vehicle type of brand 'Tesla'.")
    public Vehicle getTeslaVehicle() {
        var vehicle = new Vehicle();
        vehicle.setBrand("Tesla");

        return vehicle;
    }

    @Bean({"audiVehicle", "myFavoriteVehicle"})
    @Primary
    @DependsOn("teslaVehicle")
    public Vehicle getAudiVehicle() {
        var vehicle = new Vehicle();
        vehicle.setBrand("Audi");

        return vehicle;
    }
}
