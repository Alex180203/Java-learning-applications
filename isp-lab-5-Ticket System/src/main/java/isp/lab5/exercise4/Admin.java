package isp.lab5.exercise4;

import java.time.LocalDateTime;

public class Admin extends Application{
    private int id_num;
    private String first_name;
    private String last_name;
    TicketManager ticketManager;
    private Ticket []tickets;
    public Admin(String username,String password,int id_num, String first_name, String last_name) {
        super(username,password);
        this.id_num = id_num;
        this.first_name = first_name;
        this.last_name = last_name;
        this.tickets=new Ticket[20];
    }

    public TicketManager getTicketManager() {
        return ticketManager;
    }

    public void setTicketManager(TicketManager ticketManager) {
        this.ticketManager = ticketManager;
    }

    public Ticket[] getTickets() {
        return tickets;
    }

    public void setTickets(Ticket[] tickets) {
        this.tickets = tickets;
    }

    public int getId_num() {
        return id_num;
    }

    public void setId_num(int id_num) {
        this.id_num = id_num;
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

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }
    @Override
    public void userType(){
        System.out.println("Welcome in your admin account!!");
    }

    public void checkTicket(Ticket []tickets) {
        boolean ok = false;
        if (tickets != null) {
            for (Ticket ticket : tickets) {
                if (ticket != null) {
                    if (ticket.isAvailable()) {
                        ok = true;
                        break;
                    }
                } else {
                    System.out.println("The ticket doesn't exist!");
                }
            }
        }
        else {
            System.out.println("There are any tickets available!!");
        }

        if (ok) {
            System.out.println("You are free to enter!!");
        } else {
            System.out.println("Unfortunately, you cannot enter!!");
        }
    }


}
