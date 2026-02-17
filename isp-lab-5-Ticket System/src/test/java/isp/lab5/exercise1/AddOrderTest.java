package isp.lab5.exercise1;


import org.junit.Assert;
import org.junit.Test;

import java.time.LocalDateTime;


public class AddOrderTest {
    @Test
    public void TestAddOrder(){
        Product product1=new Product("prod001","Laptop",3500,ProductCategory.ELECTRONICS);
        Product product2=new Product("prod002","PS5",2500,ProductCategory.ELECTRONICS);
        Product product3=new Product("prod003","OralB",120,ProductCategory.FASHION);
        Order order = new Order("001", LocalDateTime.now(),0);

        order.addProduct(product1);
        Assert.assertEquals(3500,order.getTotalPrice(),0.01);
        Assert.assertEquals(1,order.getProductNum(),0.01);

        order.addProduct(product2);
        Assert.assertEquals(6000,order.getTotalPrice(),0.01);
        Assert.assertEquals(2,order.getProductNum(),0.01);

        order.addProduct(product3);
        Assert.assertEquals(6120,order.getTotalPrice(),0.01);
        Assert.assertEquals(3,order.getProductNum(),0.01);
    }
}
