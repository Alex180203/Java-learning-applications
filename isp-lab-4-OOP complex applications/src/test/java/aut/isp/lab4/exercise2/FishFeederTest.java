package aut.isp.lab4.exercise2;

import aut.isp.lab4.exercise2.FishFeeder;
import org.junit.Assert;
import org.junit.Test;

public class FishFeederTest {
    @Test
    public void TestFishFeeder(){
        FishFeeder fishFeeder= new FishFeeder("Manc","4322",12);
        int expected_meal=11;
        int expected_fillmeal=14;
        fishFeeder.feed();
        Assert.assertEquals(expected_meal,fishFeeder.getMeals());
        fishFeeder.fillUp();
        Assert.assertEquals(expected_fillmeal,fishFeeder.getMeals());

    }
}
