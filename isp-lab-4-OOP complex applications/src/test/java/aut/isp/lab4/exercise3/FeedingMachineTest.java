package aut.isp.lab4.exercise3;

import aut.isp.lab4.exercise2.FishFeeder;
import org.junit.Assert;
import org.junit.Test;

public class FeedingMachineTest {
    @Test
    public void TestSetCurrentTime(){
        FishFeeder fishFeeder= new FishFeeder("Manc","4322",12);
        FeedingMachine feedingMachine = new FeedingMachine("Bosch","Xc212",fishFeeder);

        feedingMachine.setCurrentTime(13f,96f);
        float expected1=0.0f;
        Assert.assertEquals(expected1,feedingMachine.getCurrentTime_min(),0.01);

        float expected2=11;

        feedingMachine.setFeedingTime(12f,15f,14f,30f);
        feedingMachine.setCurrentTime(13f,30f);
        Assert.assertEquals(expected2,fishFeeder.getMeals(),0.01);
    }
}
