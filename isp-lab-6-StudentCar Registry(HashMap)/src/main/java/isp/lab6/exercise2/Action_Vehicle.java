package isp.lab6.exercise2;

import isp.lab6.exercise1.Student;

import java.util.ArrayList;
import java.util.List;

public class Action_Vehicle {
    List<SetVehicle> vehicles;
    public Action_Vehicle() {
        this.vehicles = new ArrayList<>();
    }

    public List<SetVehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<SetVehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public void addVehicle(SetVehicle vehicle){
        vehicles.add(vehicle);
    }
    public void removeVehicle(SetVehicle vehicle){
        vehicles.remove(vehicle);
    }
    public boolean checkVin(String VIN){
        for(SetVehicle vehicle:vehicles){
            if(vehicle.getVIN().equals(VIN)){
                return true;
            }
        }
        return false;
    }
    public void displayVehicle(){
        if(vehicles!=null) {
            for(SetVehicle vehicle1:vehicles){
                System.out.println(vehicle1);
            }
        }
    }
}
