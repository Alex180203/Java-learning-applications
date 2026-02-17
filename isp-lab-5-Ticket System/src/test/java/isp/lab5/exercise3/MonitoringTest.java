package isp.lab5.exercise3;

import org.junit.Assert;
import org.junit.Test;

public class MonitoringTest {
    @Test
    public void getAvgTest() {

        Sensor [] sensors=new Sensor[2];
        TemperatureSensor temp1=new TemperatureSensor("HD1232","bed");
        PressureSensor pres1=new PressureSensor("DK1584","Cup");

        temp1.setTemperature(23.1);
        pres1.setPressure(1.1);
        sensors[0]=temp1;
        sensors[1]=pres1;

        MonitoringService monitoringService=new MonitoringService(sensors);

        Assert.assertEquals(12.1,monitoringService.getAverageAllSensors(),0.01);


    }
    @Test
    public void getAvgTempTest() {

        Sensor [] sensors=new Sensor[2];
        TemperatureSensor temp1=new TemperatureSensor("HD1232","bed");
        TemperatureSensor temp2=new TemperatureSensor("MN232","table");

        temp1.setTemperature(23.1);
        temp2.setTemperature(21.1);
        sensors[0]=temp1;
        sensors[1]=temp2;

        MonitoringService monitoringService=new MonitoringService(sensors);

        Assert.assertEquals(22.1,monitoringService.getAverageTemperaturesSensors(),0.01);


    }
}
