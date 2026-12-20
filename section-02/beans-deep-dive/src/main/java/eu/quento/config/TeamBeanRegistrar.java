package eu.quento.config;

import eu.quento.beans.BasketballTeam;
import eu.quento.beans.FootballTeam;
import org.springframework.beans.factory.BeanRegistrar;
import org.springframework.beans.factory.BeanRegistry;
import org.springframework.core.env.Environment;

import java.util.Random;

public class TeamBeanRegistrar implements BeanRegistrar {

    @Override
    public void register(BeanRegistry registry, Environment env) {
        int num = new Random().nextInt(100);
        boolean isEven = num % 2 == 0;

        if (isEven) {
            registry.registerBean("footballTeam", FootballTeam.class, spec -> spec.supplier(
                    context -> {
                        var team = new FootballTeam();
                        team.setName("Olympiakos");

                        return team;
                    }
            ));
        } else {
            registry.registerBean("basketballTeam", BasketballTeam.class, spec -> spec.supplier(
                    context -> {
                        var team = new BasketballTeam();
                        team.setName("Olympiakos");

                        return team;
                    }
            ));
        }
    }
}
