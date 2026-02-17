package isp.lab5.exercise2;

import org.junit.Assert;
import org.junit.Test;

public class ChargeableTest {
    @Test
    public void TestCharge(){
        Laptop laptop = new Laptop(28);
        SmartPhone smartPhone=new SmartPhone(40);
        SmartWatch smartWatch = new SmartWatch(35);

        laptop.charge(40);
        smartPhone.charge(25);
        smartWatch.charge(15);


        Assert.assertEquals(100,smartWatch.getBatteryLevel());
        Assert.assertEquals(100,smartPhone.getBatteryLevel());
        Assert.assertEquals(100,laptop.getBatteryLevel());

    }
}
