package isp.lab3.exercise5;

public class Exercise5 {
    public static void main(String[] args) {
     VendingMachine produs_set= new VendingMachine();
     VendingMachine produs = new VendingMachine(1,3.5,"Chio",3);
     VendingMachine produs1 = new VendingMachine(2,4.2,"Oreo",5);


     produs_set.setBalance(12.3);
     produs.setBalance(produs_set.getBalance());
     produs1.setBalance(produs.getBalance());
     produs.userMenu();
     produs1.userMenu();
    }
}
