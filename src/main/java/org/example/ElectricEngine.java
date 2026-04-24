package org.example;

public class ElectricEngine implements Engine {
    private int speed;
    public ElectricEngine(int speed) {
        this.speed = speed;
    }

    @Override
    public void increase() {
        this.speed ++;
    }

    @Override
    public void decrease() {
        if(this.speed > 0)
            this.speed --;
    }

    @Override
    public void setSpeed(int s) {
        this.speed = s;
    }

    @Override
    public int getSpeed() {
        return this.speed;
    }
}
