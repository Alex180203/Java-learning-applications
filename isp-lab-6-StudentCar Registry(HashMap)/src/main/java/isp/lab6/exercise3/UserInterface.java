package isp.lab6.exercise3;

import java.util.*;

public class UserInterface {

    private List<Product> productList;
    private HashMap<String, ActiveSession> sessionHashMap;
    private OnlineStore onlineStore;
    private LoginSystem loginSystem;

    public List<Product> getProductList() {
        return productList;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }

    public HashMap<String, ActiveSession> getSessionHashMap() {
        return sessionHashMap;
    }

    public void setSessionHashMap(HashMap<String, ActiveSession> sessionHashMap) {
        this.sessionHashMap = sessionHashMap;
    }

    public UserInterface() {
    }

    public UserInterface(OnlineStore onlineStore, LoginSystem loginSystem) {
        this.onlineStore = onlineStore;
        this.loginSystem = loginSystem;
        this.loginSystem.setStore(onlineStore);
    }

    public void loadInterface() {
        Scanner scanner = new Scanner(System.in);

        onlineStore = new OnlineStore();
        loginSystem = new LoginSystem(onlineStore);
        productList = onlineStore.getProducts();

        String username = "";
        boolean isconnected = false;
        boolean exitFunc = false;
        while (!exitFunc) {
            while (!isconnected) {
                System.out.println("Choose the digit corresponding to Register/Login:");
                System.out.println("1:Register");
                System.out.println("2:Login");
                int choice1 = scanner.nextInt();
                switch (choice1) {
                    case 1: {
                        System.out.println("\nInput username : ");
                        String userhold = scanner.next();
                        System.out.println("Input password : ");
                        String passhold = scanner.next();
                        loginSystem.register(userhold, passhold);
                        username = userhold;
                        isconnected = true;
                        break;
                    }
                    case 2: {
                        System.out.println("\nInput username : ");
                        String userhold = scanner.next();
                        username = userhold;
                        System.out.println("Input password : ");
                        String passhold = scanner.next();
                        isconnected = loginSystem.login(userhold, passhold);
                        break;
                    }
                    default:
                        System.out.println("Invalid option!");
                }
            }

            if (isconnected) {
                System.out.println("Choose your option: ");
                System.out.println("1:Add product");
                System.out.println("2:View cart");
                System.out.println("3:Checkout");
                System.out.println("4:Exit!");
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        System.out.println("No. of products available: ");
                        for (int i = 0; i < productList.size(); i++) {
                            System.out.print((i + 1));
                            onlineStore.getProductsSorted(Comparator.comparing(Product::getName));
                            System.out.println(productList.get(i));
                        }
                        System.out.println("Select the number of product: ");
                        int productNo = scanner.nextInt();
                        System.out.println("Select the quantity");
                        int quantityNo = scanner.nextInt();
                        onlineStore.addToCart(username, productList.get(productNo - 1), quantityNo);
                        break;
                    case 2:
                        System.out.println("Shopping cart: ");
                        ActiveSession activeSession = onlineStore.getActiveSessionByUserName(username);
                        if (activeSession != null && activeSession.getShoppingCart() != null) {
                            Map<Product, Integer> shoppingCart1 = activeSession.getShoppingCart();

                            for (Map.Entry<Product, Integer> entry : shoppingCart1.entrySet()) {
                                System.out.println(entry.getKey() + ", Quantity: " + entry.getValue());
                            }
                        }
                        break;

                    case 3:
                        System.out.println("Checkout: ");
                        System.out.println(onlineStore.checkOut(username));
                        break;
                    case 4:
                        System.out.println("Exiting...");
                        exitFunc = true;
                        break;
                    default:
                        System.out.println("Invalid choice!!");
                }
            }
        }

    }
}

