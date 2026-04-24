package org.example;

public class Car {

        private Engine engine;
        private int speed;



    public Car(Engine engine) {
        this.speed=0;
        this.engine = engine;
    }

    public void replceEngine(Engine engine){
        this.engine = engine;
        this.engine.setSpeed(this.speed);
    }

    public void start(){
        this.speed = 0;
        this.engine.setSpeed(0);
        System.out.println("starting");
    }

    public void stop(){
        this.speed = 0;
        this.engine.setSpeed(0);
        System.out.println("stopping");
    }

    public void accelerate(){
        if(this.engine.getSpeed() < 200) {
            this.speed += 20;
            this.engine.setSpeed(this.speed);
        }
    }

    public void brake(){
        if(this.engine.getSpeed() > 0) {
            this.speed -= 20;
            this.engine.setSpeed(this.speed);
        }
    }

    public int getSpeed(){
        System.out.println("car speed ="+this.speed+" engine speed="+this.engine.getSpeed());
        return this.speed;
    }

}
