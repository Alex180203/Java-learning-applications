package isp.lab5.exercise4;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Scanner;

public class Client extends Application implements PaymentGateway{
    private int id_number;
    private String first_name;
    private String last_name;
    private int age;
    private double balance;
    private Ticket [] tickets;
    TicketManager ticketManager;

    public Client(String username,String password,int id_number,String first_name, String last_name, int age,TicketManager ticketManager) {
        super(username,password);
        this.id_number = id_number;
        this.first_name = first_name;
        this.last_name = last_name;
        this.age = age;
        this.ticketManager=ticketManager;
    }

    public int getId_number() {
        return id_number;
    }

    public void setId_number(int id_number) {
        this.id_number = id_number;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public TicketManager getTicketManager() {
        return ticketManager;
    }

    public void setTicketManager(TicketManager ticketManager) {
        this.ticketManager = ticketManager;
    }

    @Override
    public void userType() {
        System.out.println("Welcome in your client account!");
    }

    @Override
    public void validate(Ticket [] tickets){
        System.out.println("You're not allowed to validate!!!");
    }
    @Override
    public void introduce() {
        int no_card,month_exp,yr_exp,CVV;
        String name;
            Scanner scanner = new Scanner(System.in);
            System.out.print("Introduce the card number: ");
            no_card = scanner.nextInt();
            System.out.println();
        scanner.nextLine();

            System.out.print("Introduce the month of expiration: ");
            month_exp=scanner.nextInt();
            System.out.println();
            scanner.nextLine();

            System.out.print("Introduce the year of expiration: ");
            yr_exp=scanner.nextInt();
            System.out.println();
            scanner.nextLine();

            System.out.print("Introduce the name of user: ");
            name=scanner.nextLine();
            System.out.println();

            System.out.print("Introduce the CVV of card: ");
            CVV=scanner.nextInt();
            System.out.println();
             scanner.nextLine();

            if(no_card!=0 && name!=null && month_exp!=0 && yr_exp!=0 && CVV!=0 ){
                System.out.println("Your card dates are introduced successfully!!");
            }
            else {
                System.out.println("There is an error! One or more field is null!!");
            }

    }
    public void BuyTickets(Ticket []tickets) {
        double totalPrice=0;
        for(Ticket ticket:tickets) {
                totalPrice+=ticket.getPrice();
            }
        if(balance>=totalPrice) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("How many tickets do you wanna buy?");
            int no_ticket=scanner.nextInt();

            if(balance>=no_ticket*totalPrice){
                ticketManager.generate_id(no_ticket);
                System.out.println("You have bought the tickets successfully!!");
                balance-=no_ticket*totalPrice;
                System.out.println(balance);
            }
            else{
                System.out.println("Your balance is not enough!! ");
            }
        }
        else {
            System.out.println("Your balance is too low!!");
        }
    }
    public void ViewTickets(Ticket [] tickets){
        System.out.println("You have: ");
        for(Ticket ticket:tickets){
            System.out.println("Ticket ID: " + Arrays.toString(ticket.getTicket_id()));
            System.out.println("Price: $" + ticket.getPrice());
            System.out.println("Date and Time: " + ticket.getDateTime());
            System.out.println("Place: " + ticket.getPlace());
            System.out.println("Event: " + ticket.getEvent());
            System.out.println();
        }
    }
}
