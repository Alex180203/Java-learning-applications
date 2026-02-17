package isp.lab3.exercise4;

public class Exercise4 {
    public static void main(String[] args) {
    MyPoint point =new MyPoint();
    MyPoint point1 =new MyPoint(2.1,3.76,22.2);
    MyPoint point2 = new MyPoint(1.2,4.3,4.7);

    System.out.println(point.distance(2.3,1,5.4));
    System.out.println(point1.distance(2.3,1,5.4));

    System.out.println(point1.distance1(point2));

    }
}
