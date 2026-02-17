package isp.lab6.exercise3;

import java.util.*;
import java.util.stream.Collectors;

public class OnlineStore {
    private List<Product> products = new ArrayList<>();
    private HashMap<String, ActiveSession> sessions = new HashMap<>();

    public OnlineStore() {
        Product product1 = new Product("Colgate", 10);
        Product product2 = new Product("Gillete", 15);
        Product product3 = new Product("Sensodyine", 20);
        Product product4 = new Product("Dr.Max", 25);
        Product product5 = new Product("Colgate", 5);
        Product product6 = new Product("Big", 10);

        products.add(product1);
        products.add(product2);
        products.add(product3);
        products.add(product4);
        products.add(product5);
        products.add(product6);
    }


    public OnlineStore(List<Product> products, HashMap<String, ActiveSession> sessions) {
        this.products = products;
        this.sessions = sessions;
    }


    public List<Product> getProducts() {
        return products;
    }

    public List<Product> getProductsSorted(Comparator<Product> Criteria) {
        Collections.sort(products, (p1, p2) -> {

            int cr = p1.getName().compareTo(p2.getName());
            if (cr == 0) {
                double cr1 = p1.getPrice();
                double cr2 = p2.getPrice();
                cr = Double.compare(cr1, cr2);
            }
            return cr;
        });
        return products;
    }

    void addSession(String username) {
        sessions.put(username, new ActiveSession(username));
    }

    public void removeSession(String username) {
        boolean ok = sessions.entrySet().removeIf(e -> e.getValue().getUsername().equals(username));
        if (ok) {
            System.out.println("The user " + username + " has been removed!");
        } else {
            System.out.println("The user  " + username + " cannot be removed!");
        }
    }

    public void addToCart(String username, Product product, int quantity) {
        addSession(username);
        ActiveSession activeSession = sessions.get(username);

        if (activeSession != null) {
            activeSession.addToCart(product, quantity);
            System.out.println("Product added to cart successfully for user: " + username);
        } else {
            System.out.println("Failed to add product to cart. No session found for user: " + username);
        }
    }

    public String checkOut(String username) {
        addSession(username);
        ActiveSession activeSession = sessions.get(username);
        StringBuilder stringBuilder = new StringBuilder();

        if (activeSession != null) {
            stringBuilder.append("Order of user: ").append(username).append('\n');
            activeSession.getShoppingCart().forEach((product1, quantity1) -> {
                String productString = product1.toString();
                stringBuilder.append(productString).append(" ,Quantity: ").append(quantity1).append('\n');
            });
        } else {
            return "There isn't any product ordered!";
        }
        return stringBuilder.toString();
    }

    public ActiveSession getActiveSessionByUserName(String username) {
        return sessions.get(username);
    }

    @Override
    public String toString() {
        return "\nOnlineStore{" +
                "products=" + products +
                ", sessions=" + sessions +
                '}';
    }
}
