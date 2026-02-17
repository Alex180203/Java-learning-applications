package isp.lab5.exercise1;

import java.time.LocalDateTime;

public class Exercise1 {

    public static void main(String[] args) {
        Address address = new Address("3rd New St.", "Vaslui");

        Customer customer = new Customer("cust001", "Jane Doe", "123-7456");
        customer.setAddress(address);

        Product product1 = new Product("prod001", "shovel", 200, ProductCategory.HOME_AND_GARDEN);
        Product product2 = new Product("prod002", "shampoo", 30, ProductCategory.BEAUTY);
        Product product3 = new Product("prod003", "laptop", 4000, ProductCategory.ELECTRONICS);

        Order order1 = new Order("order1234", LocalDateTime.now(), 0);
        order1.setCustomer(customer);
        order1.addProduct(product1);
        order1.addProduct(product3);
        System.out.println(order1);

        Order order2 = new Order("order2234", LocalDateTime.now(), 0);
        order2.setCustomer(customer);
        order2.addProduct(product2);
        System.out.println(order2);
    }
}
