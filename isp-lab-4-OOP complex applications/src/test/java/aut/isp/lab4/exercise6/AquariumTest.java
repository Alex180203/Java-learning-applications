package aut.isp.lab4.exercise6;

import aut.isp.lab4.exercise2.FishFeeder;
import org.junit.Assert;
import org.junit.Test;


public class AquariumTest {
    @Test
    public void TestPH_Monitor() {
        FishFeeder fishFeeder = new FishFeeder("Mjs", "3218", 13);
        Aquarium acv2 = new Aquarium("Bosn", "X2120", fishFeeder);
        PH_Monitor phMonitor = new PH_Monitor("Aquarium", 2.2f);

        acv2.setPhMonitor(phMonitor);
        phMonitor.setValuePh(6.5f);
        boolean expected1=false;
        phMonitor.PH_Sensor();
        Assert.assertEquals(expected1,phMonitor);

    }
}
