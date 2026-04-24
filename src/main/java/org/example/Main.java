package org.example;


public class Main {
    public static void main(String[] args) {

//        Types gas or electric or hybrid
        Car C=CarFactory.createCar("hybrid");
        System.out.println("Initial speed: " + C.getSpeed());

        C.accelerate();
        System.out.println("Speed after accelerating: " + C.getSpeed());

        C.accelerate();
        System.out.println("Speed after accelerating: " + C.getSpeed());

        C.accelerate();
        System.out.println("Speed after accelerating: " + C.getSpeed());

        C.brake();
        System.out.println("Speed after decelerating: " + C.getSpeed());


        CarFactory.replaceEngine(C,"electric");
        System.out.println("Speed after replacing: " + C.getSpeed());


        C.accelerate();
        System.out.println("Speed after accelerating: " + C.getSpeed());

        C.accelerate();
        System.out.println("Speed after accelerating: " + C.getSpeed());

        C.accelerate();
        System.out.println("Speed after accelerating: " + C.getSpeed());



    }
}
