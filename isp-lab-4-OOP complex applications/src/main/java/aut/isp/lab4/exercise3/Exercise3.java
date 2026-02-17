package aut.isp.lab4.exercise3;
import aut.isp.lab4.exercise2.FishFeeder;

public class Exercise3 {
    public static void main(String[] args) {
        FishFeeder mancat = new FishFeeder("Mariel","2000",14);
        FeedingMachine mancarica= new FeedingMachine("Marinel","L3",mancat);

        mancarica.setFeedingTime(13f,00f,15f,30f);
        mancarica.setCurrentTime(14f,15f);


        System.out.println(mancarica.toString());
    }
}
