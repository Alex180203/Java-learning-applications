package isp.lab3.exercise5;

import org.junit.Assert;
import org.junit.Test;

public class VendingMachineTest {
    @Test
    public void testdisplayProducts(){
    VendingMachine produs1 = new VendingMachine(2,4.2,"Oreo",5);
    produs1.displayProducts();
    Assert.assertEquals("Oreo",produs1.getProduct());
    }
    @Test
    public void testInsertCoins(){
        VendingMachine produs1 = new VendingMachine(2,4.2,"Oreo",5);
        produs1.insertCoin(1);
        Assert.assertEquals(1,produs1.getBalance(),0.000001);
    }
    @Test
    public void testSelectProduct(){
        VendingMachine produs1 = new VendingMachine(2,4.2,"Oreo",5);
        Assert.assertEquals("Oreo", produs1.selectProduct(2));
    }
}
