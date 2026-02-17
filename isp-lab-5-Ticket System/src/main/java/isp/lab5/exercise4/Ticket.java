package isp.lab5.exercise4;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

public class Ticket {
    private int [] ticket_id=new int[10];
    private double price;
    private int no_tickets;
    private LocalDateTime dateTime;
    private String place;
    private String event;
    TicketManager ticketManager;

    public Ticket(double price, LocalDateTime dateTime, String place, String event,TicketManager ticketManager) {

        this.price = price;
        this.dateTime = dateTime;
        this.place = place;
        this.event = event;
        this.ticket_id=new int[no_tickets];
    }
    public boolean isAvailable(){
        LocalDateTime dateTime1=LocalDateTime.of(2024,12,5,19,5);
        return dateTime1.isBefore(dateTime) || dateTime1.isEqual(dateTime);
    }
    public int[] getTicket_id() {
        return ticket_id;
    }

    public void setTicket_id(int [] ticket_id) {
        this.ticket_id = ticket_id;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public String getEvent() {
        return event;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public int getNo_tickets() {
        return no_tickets;
    }

    public void setNo_tickets(int no_tickets) {
        this.no_tickets = no_tickets;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ticket ticket = (Ticket) o;
        return Double.compare(price, ticket.price) == 0 && no_tickets == ticket.no_tickets && Arrays.equals(ticket_id, ticket.ticket_id) && Objects.equals(dateTime, ticket.dateTime) && Objects.equals(place, ticket.place) && Objects.equals(event, ticket.event) && Objects.equals(ticketManager, ticket.ticketManager);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(price, no_tickets, dateTime, place, event, ticketManager);
        result = 31 * result + Arrays.hashCode(ticket_id);
        return result;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticket_id=" + Arrays.toString(ticket_id) +
                ", price=" + price +
                ", no_tickets=" + no_tickets +
                ", dateTime=" + dateTime +
                ", place='" + place + '\'' +
                ", event='" + event + '\'' +
                ", ticketManager=" + ticketManager +
                '}';
    }
}
