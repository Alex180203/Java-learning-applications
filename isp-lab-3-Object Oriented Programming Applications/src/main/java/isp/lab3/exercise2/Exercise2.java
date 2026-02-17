package isp.lab3.exercise2;

public class Exercise2 {
    public static void main(String[] args) {
        Rectangle rectangle=new Rectangle(2,1);
        Rectangle rectangle1=new Rectangle(2,1,"Red");

        System.out.println("Rectangle: " + rectangle.getWidth());
        System.out.println("Rectangle: " + rectangle1.getColor());
        System.out.println("Rectangle: " + rectangle.getPerimeter());
        System.out.println("Rectangle: " + rectangle.getArea());
        System.out.println("Rectangle: " + rectangle.getLength());

        System.out.println();

    }
}
