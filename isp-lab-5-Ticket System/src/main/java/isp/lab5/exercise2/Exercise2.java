package isp.lab5.exercise2;

public class Exercise2 {
    public static void main(String[] args) {
        Laptop laptop=new Laptop(54);
        SmartPhone smartPhone=new SmartPhone(45);
        SmartWatch smartWatch=new SmartWatch(15);


        laptop.charge(50);
        smartPhone.charge(40);
        smartWatch.charge(15);

    }


}
