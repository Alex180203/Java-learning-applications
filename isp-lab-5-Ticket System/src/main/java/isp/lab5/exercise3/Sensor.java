package isp.lab5.exercise3;

public abstract class Sensor {
    private String installLocation;
    private String Name;
    public double getTemperature(){
        return 0.0;
    }
    public double getPressure(){
        return 0.0;
    }
    public Sensor(String installLocation,String Name){
        this.installLocation=installLocation;
        this.Name=Name;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getInstallLocation() {
        return installLocation;
    }

    public void setInstallLocation(String installLocation) {
        this.installLocation = installLocation;
    }
}
