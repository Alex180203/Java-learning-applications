package isp.lab3.exercise5;

import java.util.Scanner;

public class VendingMachine {
    private int id;
    private double cost_product;
    private double balance;
    private String product;
    private int quantities;

    public VendingMachine(double balance,int quantities){
        this.balance=balance;
        this.quantities=quantities;
    }
    public VendingMachine(){}
    public int getQuantities() {
        return quantities;
    }

    public void setQuantities(int quantities) {
        this.quantities = quantities;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public VendingMachine(int id,double cost_product,String product,int quantities){
        this.id=id;
        this.cost_product=cost_product;
        this.product=product;
        this.quantities=quantities;
    }
    public void displayProducts(){
        System.out.println("The product : " + this.product + " with ID : " + this.id);
    }

    public void insertCoin(int value){
        this.balance+=value;
    }
    public String selectProduct(int id){
        if(id==this.id){
            return this.product;
        }
        else {
            return null;
        }
    }
    public void modified_product(int id) {
        if (id == this.id && this.balance >= 0 && this.balance >= this.cost_product) {
            this.balance -= this.cost_product;
            this.quantities -= 1;
        }
    }
    public void displayCredit(){
        System.out.println(this.balance);
    }
    public void displayQuantities(){
        System.out.println(this.quantities);
    }
    public void userMenu(){
        Scanner scanner = new Scanner(System.in);
        int read,value_introduced,selected_product;
        while (true) {
            System.out.println("Select your option");
            System.out.println("1:Display product\n2:Insert coins\n3:Select Product\n4:Balance\n");
            read=scanner.nextInt();
            System.out.println();
            switch (read){
                case 1:
                    displayProducts();
                break;

                case 2:
                    Scanner scanner1 = new Scanner(System.in);
                    System.out.printf("Introduce the value which to be added: ");
                    value_introduced=scanner1.nextInt();
                    insertCoin(value_introduced);
                break;

                case 3:
                    Scanner scanner2 = new Scanner(System.in);
                    System.out.printf("Introduce the id of product: ");
                    selected_product= scanner2.nextInt();
                    modified_product(selected_product);
                    System.out.println(selectProduct(selected_product));

                break;

                case 4:
                    displayCredit();
                    displayQuantities();
                break;

                default:
                    System.out.println("Incorrect Option! Try Again!");
                    break;
            }
        }
    }
}
