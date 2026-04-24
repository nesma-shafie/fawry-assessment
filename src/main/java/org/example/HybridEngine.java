package org.example;

public class HybridEngine  implements Engine {

    private final GasEngine gasEngine;
    private final ElectricEngine electricEngine;
    private Engine currentEngine;
    public HybridEngine() {
        this.gasEngine = new GasEngine(0);
        this.electricEngine = new ElectricEngine(0);
        this.currentEngine = this.electricEngine;
    }


    @Override
    public void increase() {
        currentEngine.increase();
    }

    @Override
    public void decrease() {
        currentEngine.decrease();
    }

    @Override
    public void setSpeed(int s) {
        if(s<50){
            electricEngine.setSpeed(s);
            gasEngine.setSpeed(0);
            currentEngine=electricEngine;
            System.out.println("Electric Engine is running with speed "+s+"gas engine is off");
        }
        else{
            gasEngine.setSpeed(s);
            electricEngine.setSpeed(0);
            currentEngine=gasEngine;
            System.out.println("Gas Engine is running with speed "+s+"electric engine is off");
        }
    }

    @Override
    public int getSpeed() {
        return this.currentEngine.getSpeed();
    }
}
