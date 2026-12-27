package ticket;

public class Ticket {

    public void printTicket(String movie, int tickets, int amount) {

        System.out.println("\n================================");
        System.out.println("       CINEBOOK TICKET");
        System.out.println("================================");

        System.out.println("Movie Name : " + movie);
        System.out.println("Tickets    : " + tickets);
        System.out.println("Total Price: Rs." + amount);

        System.out.println("--------------------------------");
        System.out.println("     BOOKING SUCCESSFUL!");
        System.out.println("       THANK YOU!");
        System.out.println("================================");
    }
}