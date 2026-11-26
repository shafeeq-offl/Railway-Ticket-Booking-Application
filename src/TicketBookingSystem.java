import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Queue;

public class TicketBookingSystem {

    // constants
    private static final int SEATS_PER_BERTH = 21;
    private static final int MAX_WAITING_LIST = 10;
    private static final int MAX_RAC_SEATS = 18;
    private static final int SENIOR_CITIZEN_AGE = 60;

    // ticket_id increments
    private Long ticketCounter;

    // to store thr available berths
    private List<BerthType> availableBerths;
    // to store the RAC passengers
    private Queue<Passenger> racQueuePassengers;
    // to store waiting list passengers
    private Queue<Passenger> waitingListPassengers;
    // to store the confirmed passengers
    private List<Passenger> confirmedPassengers;

    public TicketBookingSystem() {
        this.ticketCounter = 1L;
        this.availableBerths = new ArrayList<>();
        this.racQueuePassengers = new LinkedList<>();
        this.waitingListPassengers = new LinkedList<>();
        this.confirmedPassengers = new ArrayList<>();
        // allocate the seats in the available berths
        for (int i = 0; i < SEATS_PER_BERTH; i++) {
            availableBerths.add(BerthType.UPPER);
            availableBerths.add(BerthType.MIDDLE);
            availableBerths.add(BerthType.LOWER);
        }
    }

    public void bookTicket(String name, int age, Gender gender, BerthType preferenceBerth) {
        String ticketId = "T" + ticketCounter++;
        Passenger passenger;
        if (!availableBerths.isEmpty()) {
            BerthType allocatedBerth = allocateBerth(age, gender, preferenceBerth);
            passenger = new Passenger(name, age, gender, preferenceBerth, allocatedBerth, ticketId);
            confirmedPassengers.add(passenger);
            availableBerths.remove(allocatedBerth);
            System.out.println("Ticket Confirmed->" + passenger.getName() + " at Berth " + passenger.getAllocatedBerth());
        }
        // if all berths are full, assign RAC.
        else if (racQueuePassengers.size() < MAX_RAC_SEATS) {
            passenger = new Passenger(name, age, gender, preferenceBerth, BerthType.RAC, ticketId);
            racQueuePassengers.offer(passenger);
            System.out.println("Ticket in RAC->" + passenger.getName());
        }
        // If RAC is full, assign Waiting List.
        else if (waitingListPassengers.size() < MAX_WAITING_LIST) {
            passenger = new Passenger(name, age, gender, preferenceBerth, BerthType.WAITING, ticketId);
            waitingListPassengers.add(passenger);
            System.out.println("Ticket in Waiting->" + passenger.getName());
        }
        else {
            ticketCounter--;
            System.out.println("No seats available");
        }
    }

    private BerthType allocateBerth(int age, Gender gender, BerthType preferenceBerth) {
        //If the passenger is a senior citizen (>60 years) or a female, a lower berth should be allocated if available
        if ((age > SENIOR_CITIZEN_AGE || gender == Gender.FEMALE) && availableBerths.contains(BerthType.LOWER)) {
            return BerthType.LOWER;
        }
        // if the preference berth available, allocate it.
        if (availableBerths.contains(preferenceBerth)) {
            return preferenceBerth;
        }
        // otherwise allocate first available berth.
        return availableBerths.get(0);
    }

    public void cancelTicket(String ticketId) {
        Optional<Passenger> passengerOptional = confirmedPassengers
                .stream()
                .filter(passenger -> passenger.getTicketId().equals(ticketId))
                .findFirst();
        if (passengerOptional.isEmpty()) {
            System.out.println("Invalid Ticket");
            return;
        }
        if (passengerOptional.isPresent()) {
            Passenger passenger = passengerOptional.get();
            confirmedPassengers.remove(passenger);
            availableBerths.add(passenger.getAllocatedBerth());
            System.out.println("Ticket cancelled for Ticket ID->" + passenger.getTicketId());
            if (!racQueuePassengers.isEmpty()) {
                Passenger racPassenger = racQueuePassengers.poll();
                BerthType allocatedBerth = allocateBerth(racPassenger.getAge(), racPassenger.getGender(), racPassenger.getPreferenceBerth());
                racPassenger.setAllocatedBerth(allocatedBerth);
                confirmedPassengers.add(racPassenger);
                availableBerths.remove(allocatedBerth);
                System.out.println("RAC Ticket moved to Confirmed->" + racPassenger.getName());
                if (!waitingListPassengers.isEmpty()) {
                    Passenger waitingPassenger = waitingListPassengers.poll();
                    waitingPassenger.setAllocatedBerth(BerthType.RAC);
                    racQueuePassengers.add(waitingPassenger);
                    System.out.println("Waiting Ticket to RAC Ticket->" + waitingPassenger.getName());
                }
            }
        }
        else {
            System.out.println("No confirmed ticket found with ID: " + ticketId);
        }
    }

    public void displayBookedTickets() {
        System.out.println("\n================ BOOKED TICKETS ================");
        if (confirmedPassengers.isEmpty() && racQueuePassengers.isEmpty() && waitingListPassengers.isEmpty()) {
            System.out.println("No tickets booked yet.");
            return;
        }

        if (!confirmedPassengers.isEmpty()) {
            System.out.println("--- Confirmed Passengers ---");
            for (Passenger p : confirmedPassengers) {
                System.out.println(p);
            }
        }

        if (!racQueuePassengers.isEmpty()) {
            System.out.println("\n--- RAC Passengers ---");
            for (Passenger p : racQueuePassengers) {
                System.out.println(p);
            }
        }

        if (!waitingListPassengers.isEmpty()) {
            System.out.println("\n--- Waiting List Passengers ---");
            for (Passenger p : waitingListPassengers) {
                System.out.println(p);
            }
        }
    }

    public void displayAvailableTickets() {
        long lowerCount = availableBerths.stream().filter(b -> b == BerthType.LOWER).count();
        long middleCount = availableBerths.stream().filter(b -> b == BerthType.MIDDLE).count();
        long upperCount = availableBerths.stream().filter(b -> b == BerthType.UPPER).count();

        System.out.println("\n============== AVAILABLE TICKETS ===============");
        System.out.println("Lower Berths (L)  : " + lowerCount);
        System.out.println("Middle Berths (M) : " + middleCount);
        System.out.println("Upper Berths (U)  : " + upperCount);
        System.out.println("------------------------------------------------");
        System.out.println("Total Confirmed Available : " + availableBerths.size());
        System.out.println("Available RAC Slots       : " + (MAX_RAC_SEATS - racQueuePassengers.size()));
        System.out.println("Available WL Slots        : " + (MAX_WAITING_LIST - waitingListPassengers.size()));
    }
}