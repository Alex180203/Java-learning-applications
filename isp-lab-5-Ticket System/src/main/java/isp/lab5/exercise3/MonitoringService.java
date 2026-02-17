package isp.lab5.exercise3;

public class MonitoringService {
    Sensor [] sensors=new Sensor[10];

    public MonitoringService(Sensor[] sensors) {
        this.sensors = sensors;
    }
    TemperatureSensor temperatureSensor ;
    PressureSensor pressureSensor;

    public PressureSensor getPressureSensor() {
        return pressureSensor;
    }

    public void setPressureSensor(PressureSensor pressureSensor) {
        this.pressureSensor = pressureSensor;
    }

    public TemperatureSensor getTemperatureSensor() {
        return temperatureSensor;
    }

    public void setTemperatureSensor(TemperatureSensor temperatureSensor) {
        this.temperatureSensor = temperatureSensor;
    }

    public double getAverageTemperaturesSensors(){
        double sum_temp=0.0;
        int counter_temp=0;

        for(Sensor sensor:sensors){
            if(sensor instanceof TemperatureSensor) {sum_temp+=sensor.getTemperature();
            counter_temp+=1;}
        }
        if(counter_temp==0)
            return 0;
        else {
            return sum_temp / counter_temp;
        }
        }
    public double getAverageAllSensors() {
        double sum = 0;
        int counter = 0;
        for (Sensor sensor :sensors) {
            if (sensor !=null)  {sum += sensor.getTemperature()+sensor.getPressure();
            counter += 1;}
        }
        if(counter==0)
            return 0;
        else {
            return sum / counter;
        }
        }

}
