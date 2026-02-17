package isp.lab5.exercise4;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Exercise4 {
    public static void main(String[] args) {

        TicketManager ticketManager=new TicketManager(10);
        Client client = new Client("djdj", "kdffk", 122, "Ion", "Cornoiu", 25,ticketManager);

        Ticket[] tickets = new Ticket[3];
        tickets[0] = new Ticket(25.6, LocalDateTime.of(2024, 12, 3, 21, 30), "Chicago", "American Race",ticketManager);
        tickets[1] = new Ticket(20.0, LocalDateTime.of(2024, 12, 5, 19, 05), "New York", "Concert",ticketManager);
        tickets[2] = new Ticket(30.0, LocalDateTime.of(2024, 12, 8, 12, 20), "Los Angeles", "Theater Show",ticketManager);
        Admin admin =new Admin("djd","djdj",1242,"Marius","Caraus");

        Scanner scanner=new Scanner(System.in);
        boolean ok=false;
        while(!ok)
        {
            System.out.println("Choose the type of user: ");
            System.out.println("1.Client access: ");
            System.out.println("2.Admin access: ");
            System.out.println("3.Exit: ");
            int choice=scanner.nextInt();
            switch (choice){
                case 1:
                    boolean ok1=false;
                    while(!ok1) {

                        System.out.println("Choose the option:");
                        System.out.println("1.Introduce card method:");
                        System.out.println("2.Buy the tickets:");
                        System.out.println("3.View the tickets:");
                        System.out.println("4.Introduce money:");
                        System.out.println("5.Exit the client menu:");
                        int choice1 = scanner.nextInt();
                        switch (choice1) {
                            case 1:
                                client.introduce();
                                break;
                            case 2:
                                client.BuyTickets(tickets);
                                break;
                            case 3:
                                client.ViewTickets(tickets);
                                break;
                            case 4:
                                System.out.println("Introduce the amount of money!");
                                double balance=scanner.nextDouble();
                                client.setBalance(balance);
                            case 5:
                                ok1 = true;
                            default:
                                System.out.println("Choose another option");
                        }
                    }
                break;
                case 2:
                    admin.checkTicket(tickets);
                    break;
                case 3:
                    ok=true;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("The option is not available!");
            }
        }

    }
}
