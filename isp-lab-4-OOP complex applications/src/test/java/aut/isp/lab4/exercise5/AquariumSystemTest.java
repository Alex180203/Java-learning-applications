package aut.isp.lab4.exercise5;

import aut.isp.lab4.exercise2.FishFeeder;
import org.junit.Assert;
import org.junit.Test;

public class AquariumSystemTest {
    @Test
    public void TestCheckTemperature(){
        FishFeeder fishFeeder=new FishFeeder("Mjs","3218",13);
        AquariumSystem acv1=new AquariumSystem("Bosn","X2120",fishFeeder);
        TemperatureSensor temperatureSensor=new TemperatureSensor("C",25);
        LevelSensor levelSensor=new LevelSensor("L",2.2f);
        Heater heater = new Heater();
        Alarm alarm = new Alarm();

        acv1.setPresetLevel(26f);
        acv1.setPresetTemperature(26);
        acv1.setHeater(heater);
        acv1.setAlarm(alarm);
        acv1.setLevelSensor(levelSensor);
        acv1.setTemperatureSensor(temperatureSensor);
        acv1.checkTemperature();

        boolean heaterOn=heater.isOn();
        boolean expected1=false;
        Assert.assertEquals(expected1,heaterOn);


        acv1.setLevelSensor(levelSensor);
        acv1.checkWaterLevel();

        boolean alarmOn=alarm.isOn();
        boolean expected2=false;
        Assert.assertEquals(expected2,alarmOn);

    }
}
