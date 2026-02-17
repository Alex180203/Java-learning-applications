package isp.lab5.exercise4;

import org.junit.Assert;
import org.junit.Test;

import java.time.LocalDateTime;

public class TicketAppTest {
   @Test
   public void TestBuyTicket(){
        TicketManager ticketManager=new TicketManager(10);
        Client client = new Client("djdj", "kdffk", 122, "Ion", "Cornoiu", 25,ticketManager);

        Ticket[] tickets = new Ticket[3];
        tickets[0] = new Ticket(25.6, LocalDateTime.of(2024, 12, 3, 21, 30), "Chicago", "American Race",ticketManager);
        tickets[1] = new Ticket(20.0, LocalDateTime.of(2024, 12, 5, 19, 05), "New York", "Concert",ticketManager);
        tickets[2] = new Ticket(30.0, LocalDateTime.of(2024, 12, 8, 12, 20), "Los Angeles", "Theater Show",ticketManager);
        Admin admin =new Admin("djd","djdj",1242,"Marius","Caraus");
        client.setBalance(232.2);
       client.BuyTickets(tickets);

       Assert.assertEquals(156.6,client.getBalance());

   }
}
