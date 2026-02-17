package aut.isp.lab4.exercise1;

import org.junit.Assert;
import org.junit.Test;

public class AquariumControllerTest {
    @Test
    public void TestsetCurrentTime() {
       AquariumController acv = new AquariumController("Sies","X2103");
       float expected_h=12f;
       float expected_min=30f;

       acv.setCurrentTime(12f,30f);
       Assert.assertEquals(expected_h,acv.getCurrentTime_h(),0.01);
       Assert.assertEquals(expected_min,acv.getCurrentTime_min(),0.01);

    }
    @Test
    public void TestToString(){
        AquariumController acv1 = new AquariumController("Fish Tank", "L");
        String expected="AquariumController{" +
                "manufacturer='" + "Fish Tank" + '\'' +
                ", model='" + "L" + '\'' +
                ", currentTime_h=" + 12f +
                ", currentTime_min=" + 30f +
                '}';
       Assert.assertEquals(expected,acv1.toString());
    }
}
