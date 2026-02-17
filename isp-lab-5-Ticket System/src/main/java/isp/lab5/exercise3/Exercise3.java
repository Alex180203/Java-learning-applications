package isp.lab5.exercise3;

public class Exercise3 {

    public static void main(String[] args) {
        Sensor[] sensors = new Sensor[10];
        TemperatureSensor temperatureSensor=new TemperatureSensor("Measure200", "Wall");
        TemperatureSensor temperatureSensor1=new TemperatureSensor("fvc", "Bed");
        temperatureSensor.setTemperature(23.4);
        temperatureSensor1.setTemperature(22.2);

        sensors[0] = temperatureSensor;
        sensors[1] = temperatureSensor1;

         PressureSensor pressureSensor=new PressureSensor("Preo2", "water");
         PressureSensor pressureSensor1=new PressureSensor("M232", "cup");
         pressureSensor.setPressure(1.2);
         pressureSensor1.setPressure(1.7);

         sensors[2]=pressureSensor;
         sensors[3]=pressureSensor1;

        MonitoringService monitoringService = new MonitoringService(sensors);
        System.out.println(monitoringService.getAverageTemperaturesSensors());
       System.out.println(monitoringService.getAverageAllSensors());
    }
}
