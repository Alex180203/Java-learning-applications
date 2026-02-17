package aut.isp.lab4.exercise6;

import aut.isp.lab4.exercise5.Sensor;

public class LevelSensor extends Sensor {
    public float value;

    public LevelSensor(String unitOfMeasurement, float value){
        super(unitOfMeasurement);
        this.value=value;
    }

    public float getValue() {
        return value;
    }
    public void setValue(float value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "LevelSensor{" +
                "value=" + value +
                '}';
    }
}
