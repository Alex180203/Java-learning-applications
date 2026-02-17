package isp.lab5.exercise4;

import java.util.Arrays;

public class TicketManager implements PaymentGateway {
    private int[] ticket_id = new int[10];
    private double price;
    private int no_tickets;
    private Ticket [] tickets ;
    public TicketManager(double price, int no_tickets) {
        this.price = price;
        this.no_tickets = no_tickets;
        this.ticket_id=new int[no_tickets];
        generate_id(no_tickets);
    }
    public TicketManager(int no_tickets){
        tickets=new Ticket[no_tickets];
    }
    public int[] getTicket_id() {
        return ticket_id;
    }

    public void setTicket_id(int[] ticket_id) {
        this.ticket_id = ticket_id;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getNo_tickets() {
        return no_tickets;
    }

    public void setNo_tickets(int no_tickets) {
        this.no_tickets = no_tickets;
    }

    public Ticket[] getTickets() {
        return tickets;
    }

    public void setTickets(Ticket[] tickets) {
        this.tickets = tickets;
    }

    public void generate_id(int no_tickets) {
        int k=0;
        for (int i = 0; i < no_tickets; i++) {
            ticket_id[k] = i;
            System.out.println(ticket_id[k]);
            k++;
        }
    }
    @Override
    public void introduce() {
        System.out.println("The ticket has been introduced in the system!");
    }

    @Override
    public void validate(Ticket []tickets) {
        int num_valid_tickets=0;
        if(tickets!=null){
            for (int i = 0; i < tickets.length; i++) {
                Ticket ticket = tickets[i];
                if (ticket != null && ticket.isAvailable()) {
                    System.out.println("The ticket with ID: " + Arrays.toString(ticket.getTicket_id()) + " is available");
                    num_valid_tickets += 1;
                } else {
                    System.out.println("The ticket is not valid!!");
                }
            }
        }
        else {
            System.out.println("There are not tickets to validate!!");
        }
        if(num_valid_tickets>0){
            System.out.println("You can entry!");
        }
        else {
            System.out.println("You cannot entry!");
        }
    }
}
