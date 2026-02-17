package isp.lab3.exercise4;

import org.junit.Assert;
import org.junit.Test;

public class TestMyPoint {
    @Test
   public void Testdistance() {
        MyPoint punct = new MyPoint(1.2, 3.4, 2.3);
        MyPoint punct1 = new MyPoint(3.2,9.8,1.2);

        double x1 = 2.1;
        double y1 = 4.3;
        double z1 = 3.1;
        double distance_test = punct.distance(x1, y1, z1);

        double x2 = 5.87;
        double y2 = 7.1;
        double z2 = 14.47;
        double distance_test1 = punct.distance(x2, y2, z2);

        double x3 =3.2;
        double y3 =13.3;
        double z3 =12.42;
        double distance_test2=punct.distance1(punct1);

        double x4 =3.2;
        double y4 =13.3;
        double z4 =12.42;
        double distance_test3= punct1.distance1(punct1);

        Assert.assertEquals(1.5033296378372911, distance_test,0.000001);
        Assert.assertEquals(13.55019557054436, distance_test1,0.000001);
        Assert.assertEquals(6.794850991743675, distance_test2,0.000001);
        Assert.assertEquals(0.0, distance_test3,0.000001);



    }
}
