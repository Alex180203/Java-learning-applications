package isp.lab5.exercise3;

public class PressureSensor extends Sensor{
    private double pressure;
    public PressureSensor(String name,String instalLocation){
        super(instalLocation,name);
    }
    @Override
    public double getPressure() {
        return pressure;
    }

    public void setPressure(double pressure) {
        this.pressure = pressure;
    }
}
