package aut.isp.lab4.exercise6;

import aut.isp.lab4.exercise5.Sensor;

public class TemperatureSensor extends Sensor {
    private int value;
    public TemperatureSensor(String unitOfMeasurement, int value){
        super(unitOfMeasurement);
        this.value=value;
    }
    public int getValue() {
        return value;
    }
    public void setValue(int value) {
        this.value = value;
    }
    @Override
    public String toString() {
        return "TemperatureSensor{" +
                "value=" + value +
                '}';
    }
}
