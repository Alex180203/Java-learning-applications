package isp.lab5.exercise3;

public class TemperatureSensor extends Sensor{
    private double temperature;
   public TemperatureSensor(String name,String instalLocation){
       super(instalLocation,name);
   }
   @Override
    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }
}
