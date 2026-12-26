public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema(3);

        MovieTicket ticket1 = new MovieTicket("Inception", 12, 15.0);
        MovieTicket ticket2 = new MovieTicket("Interstellar", 25, 20.0);
        MovieTicket ticket3 = new MovieTicket("Inception", 13);
        MovieTicket ticket4 = new MovieTicket("Dune", 40, 18.0);

        System.out.println("Adding tickets:");
        System.out.println("Added ticket1: " + cinema.add(ticket1));
        System.out.println("Added ticket2: " + cinema.add(ticket2));
        System.out.println("Added ticket3: " + cinema.add(ticket3));
        System.out.println("Added ticket4 (full cinema): " + cinema.add(ticket4));

        System.out.println();
        System.out.println("All tickets:");
        cinema.printAll();

        System.out.println();
        System.out.println("Booking and discount:");
        System.out.println("Book ticket1: " + ticket1.book());
        System.out.println("Book ticket1 again: " + ticket1.book());
        System.out.println("Is ticket1 available: " + ticket1.isAvailable());
        System.out.println("Cancel ticket1: " + ticket1.cancelBooking());
        System.out.println("Book ticket2: " + ticket2.book());
        ticket2.applyDiscount(25);
        System.out.println("Ticket2 after 25% discount: " + ticket2);

        System.out.println();
        System.out.println("Average price: " + cinema.averagePrice());

        System.out.println("Available tickets:");
        MovieTicket[] available = cinema.getAvailableTickets();
        for (int i = 0; i < available.length; i++) {
            System.out.println(available[i]);
        }

        System.out.println();
        System.out.println("Search by ID 3: " + cinema.findById(3));
        System.out.println("Search by movie Inception:");
        MovieTicket[] found = cinema.findByMovie("Inception");
        for (int i = 0; i < found.length; i++) {
            System.out.println(found[i]);
        }

        System.out.println();
        System.out.println("Remove ticket ID 2: " + cinema.removeById(2));
        System.out.println("All tickets after removal:");
        cinema.printAll();

        System.out.println();
        System.out.println("Validation test:");
        try {
            new MovieTicket("Bad Ticket", 10, -5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
