package aut.isp.lab4.exercise4;

import aut.isp.lab4.exercise2.FishFeeder;
public class Feeding_LightingSystem {

    private FishFeeder fishFeeder;
    private String manufacturer;
    private String model;
    private float currentTime_h;
    private float currentTime_min;
    private float Feeding_h_start;
    private float Feeding_min_start;
    private float Feeding_h_stop;
    private float Feeding_min_stop;
    private float lightsOnTime;
    private float lightsOffTime;

    public Feeding_LightingSystem(String manufacturer, String model,FishFeeder fishFeeder) {
        this.manufacturer = manufacturer;
        this.model = model;
        this.fishFeeder=fishFeeder;
    }

    public float getLightsOnTime() {
        return lightsOnTime;
    }

    public void setLightsOnTime(float lightsOnTime) {
        this.lightsOnTime = lightsOnTime;
    }

    public float getLightsOffTime() {
        return lightsOffTime;
    }

    public void setLightsOffTime(float lightsOffTime) {
        this.lightsOffTime = lightsOffTime;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public float getCurrentTime_h() {return currentTime_h;}
    public float getCurrentTime_min(){return currentTime_min;}

    public void setCurrentTime(float currentTime_h,float currentTime_min) {
        boolean ok=true;
        if(currentTime_h>=0 && currentTime_h<=23) {this.currentTime_h = currentTime_h;}
        else {
            ok=false;
        }
        if(currentTime_min>=0 && currentTime_min<=59){this.currentTime_min=currentTime_min;}
        else {
            ok=false;
        }
        if(!ok){
            System.out.println("Modify the hour or minute!!");
            return;
        }
        if((Feeding_h_start<this.currentTime_h && this.currentTime_h<Feeding_h_stop) || (Feeding_h_start == this.currentTime_h && Feeding_min_start < this.currentTime_min) ||(Feeding_h_stop==this.currentTime_h && Feeding_min_stop>currentTime_min) ) {
            fishFeeder.feed();
        }
        else{
            System.out.println("It's not the hour for feeding the fish!");
        }
        float current_hour=currentTime_h+currentTime_min/60;
        if((lightsOnTime>current_hour) || (lightsOnTime <= current_hour && current_hour < lightsOffTime)){
            System.out.println("Turning ON the lights");
        }
        else{
            System.out.println("Turning OFF the lights");
        }
    }
    public void setFeedingTime(float Feeding_h_Start,float Feeding_min_Start,float Feeding_h_stop,float Feeding_min_stop){
        if(Feeding_h_Start>=0 && Feeding_h_Start<=23) {this.Feeding_h_start=Feeding_h_Start;}
        if(Feeding_h_stop>=0 && Feeding_h_stop<=23) {this.Feeding_h_stop=Feeding_h_stop;}
        if(Feeding_min_Start>=0 && Feeding_min_Start<=59) {this.Feeding_min_start=Feeding_min_Start;}
        if(Feeding_min_stop>=0 && Feeding_min_stop<=59) {this.Feeding_min_stop=Feeding_min_stop;}
    }

    public void setLightingTime(float lightsOnTime,float lightsOffTime){
        if(lightsOnTime>=0 && lightsOnTime<=23) {this.lightsOnTime=lightsOnTime;}
        if(lightsOffTime>=0 && lightsOffTime<=23) {this.lightsOffTime=lightsOffTime;}
    }



    @Override
    public String toString() {
        return "AquariumController{" +
                "manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                ", currentTime_h=" + currentTime_h +
                ", currentTime_min=" + currentTime_min +
                ", lightsOnTime=" + lightsOnTime +
                ", lightsOffTime=" + lightsOffTime +
                ", Feeder=" + fishFeeder +
                '}';
    }

}

