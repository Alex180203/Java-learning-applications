package aut.isp.lab4.exercise4;

import aut.isp.lab4.exercise2.FishFeeder;

public class Exercise4 {
    public static void main(String[] args) {
        FishFeeder feeder=new FishFeeder("Mariel","2000",14);
        Feeding_LightingSystem luminite=new Feeding_LightingSystem("Maaiii","L20043",feeder);

        luminite.setLightingTime(8,16);
        luminite.setFeedingTime(14f,30f,16f,00f);
        luminite.setCurrentTime(15,43f);


    }
}
