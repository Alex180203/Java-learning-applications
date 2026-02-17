package isp.lab6.exercise3;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ActiveSession {
    private String username;

    private Map <Product,Integer> shoppingCart=new HashMap<>();///putem pune decat tipuri de referinta
    public ActiveSession(String username, Map<Product, Integer> shoppingCart) {
        this.username = username;
        this.shoppingCart = shoppingCart;
    }
    public void addToCart(Product product,int quantity){
        shoppingCart.put(product, quantity);
    }

    public ActiveSession(String username){
        this.username=username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Map<Product, Integer> getShoppingCart() {
        return shoppingCart;
    }


    @Override
    public String toString() {
        return "\nActiveSession{" +
                "username='" + username + '\'' +
                ", shoppingCart=" + shoppingCart +
                '}';
    }
}
