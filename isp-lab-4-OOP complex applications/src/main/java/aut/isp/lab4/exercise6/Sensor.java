package aut.isp.lab4.exercise6;

import aut.isp.lab4.exercise5.LevelSensor;
import aut.isp.lab4.exercise5.TemperatureSensor;

public class Sensor {
    private String manufacturer;
    private String model;
    private String unitOfMeassurement;
    private LevelSensor levelSensor;
    private TemperatureSensor temperatureSensor;
    public Sensor(String unitOfMeassurement){
        this.unitOfMeassurement=unitOfMeassurement;
    }
    public Sensor(String manufacturer, String model, String unitOfMeassurement){
        this.manufacturer=manufacturer;
        this.model=model;
        this.unitOfMeassurement=unitOfMeassurement;
    }

    public String getUnitOfMeassurement() {
        return unitOfMeassurement;
    }

    public void setUnitOfMeassurement(String unitOfMeassurement) {
        this.unitOfMeassurement = unitOfMeassurement;
    }

    @Override
    public String toString() {
        return "Sensor{" +
                "manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                ", unitOfMeassurement='" + unitOfMeassurement + '\'' +
                '}';
    }
}
