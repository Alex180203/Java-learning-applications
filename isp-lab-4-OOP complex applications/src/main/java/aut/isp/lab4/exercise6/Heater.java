package aut.isp.lab4.exercise6;

import aut.isp.lab4.exercise5.Actuator;

public class Heater extends Actuator {
    public void turnOn(){
        super.turnOn();
        System.out.println("Turn the heater ON!");
    }
    public void turnOff(){
        super.turnOff();
        System.out.println("Turn the heater OFF!");
    }
}
