package isp.lab6.exercise2;

public class Exercise2 {
    public static void main(String[] args) {
        SetVehicle vehicle=new SetVehicle("JDSJD","GK19","Dacia","Logan",2005);
        SetVehicle vehicle1=new SetVehicle("JD2D","GK19","BMW","E90",2015);

        Action_Vehicle actionVehicle=new Action_Vehicle();

        actionVehicle.addVehicle(vehicle);

        actionVehicle.addVehicle(vehicle1);
        actionVehicle.displayVehicle();

        actionVehicle.checkVin("JD2D");

        actionVehicle.removeVehicle(vehicle);

        actionVehicle.displayVehicle();

    }
}
