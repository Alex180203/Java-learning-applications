package aut.isp.lab4.exercise6;

import aut.isp.lab4.exercise2.FishFeeder;
import aut.isp.lab4.exercise5.Alarm;
import aut.isp.lab4.exercise5.Heater;
import aut.isp.lab4.exercise5.LevelSensor;
import aut.isp.lab4.exercise5.TemperatureSensor;

public class Aquarium {
    private FishFeeder fishFeeder;
    private String manufacturer;
    private String model;
    private float currentTime_h;
    private float currentTime_min;
    private float Feeding_h_start;
    private float Feeding_min_start;
    private float Feeding_h_stop;
    private float Feeding_min_stop;
    private int presetTemperature;
    private float presetLevel;
    private Alarm alarm;
    private Heater heater;
    private LevelSensor levelSensor;
    private TemperatureSensor temperatureSensor;
    private PH_Monitor phMonitor;
    public Aquarium(String manufacturer, String model, FishFeeder fishFeeder) {
        this.manufacturer = manufacturer;
        this.model = model;
        this.fishFeeder = fishFeeder;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public TemperatureSensor getTemperatureSensor() {
        return temperatureSensor;
    }
    public void setTemperatureSensor(TemperatureSensor temperatureSensor) {
        this.temperatureSensor = temperatureSensor;
    }

    public LevelSensor getLevelSensor() {
        return levelSensor;
    }

    public void setLevelSensor(LevelSensor levelSensor) {
        this.levelSensor = levelSensor;
    }

    public void setFishFeeder(FishFeeder fishFeeder) {
        this.fishFeeder = fishFeeder;
    }


    public Heater getHeater() {
        return heater;
    }

    public void setHeater(Heater heater) {
        this.heater = heater;
    }

    public PH_Monitor getPhMonitor() {
        return phMonitor;
    }

    public void setPhMonitor(PH_Monitor phMonitor) {
        this.phMonitor = phMonitor;
    }

    public Alarm getAlarm() {
        return alarm;
    }

    public void setAlarm(Alarm alarm) {
        this.alarm = alarm;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public float getCurrentTime_h() {
        return currentTime_h;
    }

    public float getCurrentTime_min() {
        return currentTime_min;
    }

    public float getPresetLevel() {
        return presetLevel;
    }

    public void setPresetLevel(float presetLevel) {
        this.presetLevel = presetLevel;
    }

    public int getPresetTemperature() {
        return presetTemperature;
    }

    public void setPresetTemperature(int presetTemperature) {
        this.presetTemperature = presetTemperature;
    }


    public void setCurrentTime(float currentTime_h, float currentTime_min) {
        boolean ok = true;
        if (currentTime_h >= 0 && currentTime_h <= 23) {
            this.currentTime_h = currentTime_h;
        } else {
            ok = false;
        }
        if (currentTime_min >= 0 && currentTime_min <= 59) {
            this.currentTime_min = currentTime_min;
        } else {
            ok = false;
        }
        if (!ok) {
            System.out.println("Modify the hour or minute!!");
            return;
        }
        if ((Feeding_h_start < this.currentTime_h && this.currentTime_h < Feeding_h_stop) || (Feeding_h_start == this.currentTime_h && Feeding_min_start < this.currentTime_min) || (Feeding_h_stop == this.currentTime_h && Feeding_min_stop > currentTime_min)) {
            fishFeeder.feed();
        } else {
            System.out.println("It's not the hour for feeding the fish!");
        }
    }

    public void setFeedingTime(float Feeding_h_Start, float Feeding_min_Start, float Feeding_h_stop, float Feeding_min_stop) {
        if (Feeding_h_Start >= 0 && Feeding_h_Start <= 23) {
            this.Feeding_h_start = Feeding_h_Start;
        }
        if (Feeding_h_stop >= 0 && Feeding_h_stop <= 23) {
            this.Feeding_h_stop = Feeding_h_stop;
        }
        if (Feeding_min_Start >= 0 && Feeding_min_Start <= 59) {
            this.Feeding_min_start = Feeding_min_Start;
        }
        if (Feeding_min_stop >= 0 && Feeding_min_stop <= 59) {
            this.Feeding_min_stop = Feeding_min_stop;
        }
    }

    public void checkTemperature() {
        if (temperatureSensor.getValue() <= this.presetTemperature)
            heater.turnOn();
        else
            heater.turnOff();
    }
    public void checkWaterLevel() {
        if (levelSensor.getValue() < this.presetLevel)
            alarm.turnOn();
        else
            alarm.turnOff();
    }

    @Override
    public String toString() {
        return "AquariumController{" +
                "manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                ", currentTime_h=" + currentTime_h +
                ", currentTime_min=" + currentTime_min +
                ", Feeder=" + fishFeeder +
                '}';
    }
}
