package aut.isp.lab4.exercise6;

import aut.isp.lab4.exercise5.Actuator;

public class Alarm extends Actuator {
    public void turnOn(){
        super.turnOn();
        System.out.println("Alarm is ON!");
    }

    public void turnOff(){
        super.turnOff();
        System.out.println("Alarm is OFF!");
    }
}
