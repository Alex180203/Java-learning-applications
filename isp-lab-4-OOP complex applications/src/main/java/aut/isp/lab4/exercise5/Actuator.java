package aut.isp.lab4.exercise5;

public class Actuator {
    private String manufacturer;
    private String model;
    private boolean isOn;
    private boolean status;
    public boolean isOn() {
        return isOn;
    }
    public void setOn(boolean on) {
        isOn = on;
    }

    public void turnOn() {
        if(isOn) {
            status=true;
        }
    }
    public void turnOff() {
        if(!isOn) {
            status=false;
        }
    }
    @Override
    public String toString() {
        return "Actuator{" +
                "manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                ", isOn=" + isOn +
                '}';
    }
}

