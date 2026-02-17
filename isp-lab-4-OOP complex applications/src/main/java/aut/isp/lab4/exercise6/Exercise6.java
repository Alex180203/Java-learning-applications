package aut.isp.lab4.exercise6;

import aut.isp.lab4.exercise2.FishFeeder;
import aut.isp.lab4.exercise5.*;
import aut.isp.lab4.exercise5.Alarm;
import aut.isp.lab4.exercise5.Heater;
import aut.isp.lab4.exercise5.LevelSensor;
import aut.isp.lab4.exercise5.Sensor;
import aut.isp.lab4.exercise5.TemperatureSensor;

public class Exercise6 {
    public static void main(String[] args) {
        FishFeeder feeder=new FishFeeder("Mariel","2000",14);
        TemperatureSensor temperatureSensor = new TemperatureSensor("Siemens",25);
        LevelSensor levelSensor= new LevelSensor("Siemens",2.2f);
        Alarm alarm = new Alarm();
        Heater heater = new Heater();
        Aquarium acv=new Aquarium("Maaiii","L20043",feeder);
        Sensor sensor = new Sensor("Siemens","X2000","C");
        PH_Monitor phMonitor=new PH_Monitor("Aquarium",3.4f);

        phMonitor.PH_Sensor();
    }
}
