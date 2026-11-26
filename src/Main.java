/*
The application requires handling different ticket categories:

Confirmed Tickets: 63 berths (Lower, Upper, Middle).
RAC Tickets: 9 berths (18 passengers).
Waiting List Tickets: 10 tickets max.

Conditions for Booking:
If the passenger is a senior citizen (>60 years) or a female, a lower berth should be allocated if available.
If all berths are full, assign RAC.
If RAC is full, assign Waiting List.
If Waiting List exceeds 10 passengers, display “No tickets available”.
Conditions for Cancellation:

Condition for Cancelling:
On canceling a confirmed ticket, an RAC ticket should move to confirmed, and a waiting-list ticket should move to RAC.
Conditions for Printing Tickets:

Condition for printing:
Booked Tickets: Display all confirmed passengers with details.
Available Tickets: Show available berths, RAC slots, and Waiting List slots.
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TicketBookingSystem ticketBookingSystem = new TicketBookingSystem();
        System.out.println("==================================");
        System.out.println("Railway Ticket Booking Application");
        System.out.println("==================================\n");
        System.out.println("1. Book Ticket");
        System.out.println("2. Cancel Ticket");
        System.out.println("3. Display Booked Tickets");
        System.out.println("4. Display Available Tickets");
        System.out.println("5. Quit the Application\n");
        while (true) {
            System.out.print("Enter the Option: ");
            int option = scanner.nextInt();
            switch (option) {
                case 1 -> {
                    System.out.println("Enter details(name, age, gender, berth(UPPER, MIDDLE, LOWER)");
                    String name = scanner.next();
                    int age = scanner.nextInt();
                    Gender gender = Gender.valueOf(scanner.next());
                    BerthType preferenceBerth = BerthType.valueOf(scanner.next());
                    ticketBookingSystem.bookTicket(name, age, gender, preferenceBerth);
                }
                case 2 -> {
                    System.out.println("Enter Ticket Id to cancel: ");
                    String ticketId = scanner.nextLine();
                    ticketBookingSystem.cancelTicket(ticketId);
                }
                case 3 -> {
                    ticketBookingSystem.displayBookedTickets();
                }
                case 4 -> {
                    ticketBookingSystem.displayAvailableTickets();
                }
                case 5 -> {
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);
                }
                default -> {
                    System.out.println("Invalid Input. Try Again!");
                }
            }
        }
    }
}