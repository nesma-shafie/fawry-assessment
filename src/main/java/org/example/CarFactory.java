package org.example;

public class CarFactory {

    public static Car createCar(String type) {
        Engine engine;

        switch (type.toLowerCase()) {
            case "gas":
                engine = new GasEngine(0);
                break;
            case "electric":
                engine = new ElectricEngine(0);
                break;
            case "hybrid":
                engine = new HybridEngine();
                break;
            default:
                throw new IllegalArgumentException("Invalid engine type");
        }

        return new Car(engine);
    }

    public static void replaceEngine(Car car, String type) {
        Engine engine;

        switch (type.toLowerCase()) {
            case "gas":
                engine = new GasEngine(0);
                break;
            case "electric":
                engine = new ElectricEngine(0);
                break;
            case "hybrid":
                engine = new HybridEngine();
                break;
            default:
                throw new IllegalArgumentException("Invalid engine type");
        }

        car.replceEngine(engine);
    }
}
