package aut.isp.lab4.exercise4;

import aut.isp.lab4.exercise2.FishFeeder;
import org.junit.Assert;
import org.junit.Test;

public class Feeding_LightingMachineTest {

    @Test
    public void testFeeding_LightingMachine() {
        // Create instances of dependent classes
        FishFeeder feeder=new FishFeeder("Mariel","2000",14);
        Feeding_LightingSystem luminite=new Feeding_LightingSystem("Maaiii","L20043",feeder);

        int expectedMeals = 13;
        String expectedLightsStatus = "Turning ON the lights";


        luminite.setFeedingTime(12f, 15f, 14f, 30f);
        luminite.setLightingTime(8, 15);
        luminite.setCurrentTime(13f, 35f);

        int actualMeals = feeder.getMeals();
        Assert.assertEquals(expectedMeals, actualMeals);
       

    }
}
