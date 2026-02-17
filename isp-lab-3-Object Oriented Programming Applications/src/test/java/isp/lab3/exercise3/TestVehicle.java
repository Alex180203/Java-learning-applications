package isp.lab3.exercise3;

import org.junit.Assert;
import org.junit.Test;

public class TestVehicle {
        @Test
        public void TestToString(){
        Vehicle vehicle = new Vehicle("Audi", "A4", 210, 'D');
        Vehicle vehicle1 = new Vehicle("BMW", "E46", 180, '\n');
        String expected = "Vehicle{" +
                "model='" + "Audi" + '\'' +
                ", type='" + "A4" + '\'' +
                ", speed=" + 210 +
                ", fuelType=" + 'D' +
                '}';

        String expected1 = "Vehicle{" +
                "model='" + "BMW" + '\'' +
                ", type='" + "E46" + '\'' +
                ", speed=" + 180 +
                ", fuelType=" + '\n' +
                '}';
        Assert.assertEquals(expected, vehicle.toString());
        Assert.assertEquals(expected1, vehicle1.toString());
    }
}
