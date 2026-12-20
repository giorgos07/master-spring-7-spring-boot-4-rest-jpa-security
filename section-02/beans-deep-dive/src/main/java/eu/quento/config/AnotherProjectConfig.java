package eu.quento.config;

import org.springframework.context.annotation.*;

@Configuration
public class AnotherProjectConfig {

    @Bean(name = "greeting")
    public String getGreeting() {
        return "Hello World!";
    }

    @Bean(name = "luckyNumber")
    public Integer getLuckyNumber() {
        return 7;
    }
}
