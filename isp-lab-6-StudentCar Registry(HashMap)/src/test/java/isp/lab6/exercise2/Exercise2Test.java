package isp.lab6.exercise2;

import org.junit.Assert;
import org.junit.Test;

import java.util.List;

public class Exercise2Test {
    @Test
    public void AddVehicle(){
        SetVehicle vehicle=new SetVehicle("JDSJD","GK19","Dacia","Logan",2005);
        Action_Vehicle actionVehicle=new Action_Vehicle();

        actionVehicle.addVehicle(vehicle);
        List<SetVehicle>vehicles=actionVehicle.getVehicles();
        Assert.assertTrue(vehicles.contains(vehicle));
    }
    @Test
    public void RemoveVehicle(){
        SetVehicle vehicle=new SetVehicle("JDSJD","GK19","Dacia","Logan",2005);
        Action_Vehicle actionVehicle=new Action_Vehicle();

        actionVehicle.removeVehicle(vehicle);
        List<SetVehicle>vehicles=actionVehicle.getVehicles();
        Assert.assertFalse(vehicles.contains(vehicle));
    }
    @Test
    public void CheckVinVehicle(){
        SetVehicle vehicle=new SetVehicle("JDSJD","GK19","Dacia","Logan",2005);
        Action_Vehicle actionVehicle=new Action_Vehicle();

        boolean expected=actionVehicle.checkVin("JDJD");

        Assert.assertFalse(expected);
    }
}
