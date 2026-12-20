package eu.quento.beans;

import org.springframework.stereotype.Component;

@Component
public class Engine {

    private int horsePower = 10;

    public int getHorsePower() {
        return horsePower;
    }

    public void setHorsePower(int horsePower) {
        this.horsePower = horsePower;
    }
}
