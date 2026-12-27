package main;

import java.util.Scanner;
import movie.Movie;
import booking.Booking;
import ticket.Ticket;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Movie m = new Movie();
        Booking b = new Booking();
        Ticket t = new Ticket();

        System.out.println("================================");
        System.out.println("       WELCOME TO CINEBOOK");
        System.out.println("================================");

        System.out.println("\nAvailable Movies:");

        m.displayMovies();

        System.out.print("\nSelect Movie (1-3): ");
        int choice = sc.nextInt();

        String name;

        switch (choice) {

            case 1:
                name = "Pushpa 2";
                break;

            case 2:
                name = "Devara";
                break;

            case 3:
                name = "Kalki";
                break;

            default:
                System.out.println("Invalid Movie Selection!");
                sc.close();
                return;
        }

        System.out.print("Enter Number of Tickets: ");
        int count = sc.nextInt();

        if (count <= 0) {
            System.out.println("Invalid Ticket Count!");
        } else {

            int amount = b.calculatePrice(count);

            t.printTicket(name, count, amount);
        }

        sc.close();
    }
}