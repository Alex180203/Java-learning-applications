package aut.isp.lab4.exercise5;

import aut.isp.lab4.exercise2.FishFeeder;


public class Exercise5 {
    public static void main(String[] args) {
        FishFeeder feeder=new FishFeeder("Mariel","2000",14);
        TemperatureSensor temperatureSensor = new TemperatureSensor("Siemens",25);
        LevelSensor levelSensor= new LevelSensor("Siemens",2.2f);
        Alarm alarm = new Alarm();
        Heater heater = new Heater();
        AquariumSystem acv=new AquariumSystem("Maaiii","L20043",feeder);
        Sensor sensor = new Sensor("Siemens","X2000","C");

        acv.setTemperatureSensor(temperatureSensor);
        acv.setHeater(heater);
        acv.setLevelSensor(levelSensor);
        acv.setAlarm(alarm);
        acv.setPresetTemperature(26);
        acv.setPresetLevel(2.1f);
        acv.setCurrentTime(20f,23f);
        acv.setFeedingTime(14f,30f,15f,00f);

        acv.checkTemperature();
        acv.checkWaterLevel();
        System.out.println(acv.toString());


    }
}
