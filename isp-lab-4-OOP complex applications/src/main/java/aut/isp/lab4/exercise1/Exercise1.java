package aut.isp.lab4.exercise1;

public class Exercise1 {

    public static void main(String[] args) {
        AquariumController av2= new AquariumController("Fish Tank","PLUS++");
        av2.setCurrentTime(14f,15f);
        System.out.println(av2.toString());
    }
}
