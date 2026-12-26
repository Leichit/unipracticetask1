public class MovieTicketTest {
    public static void main(String[] args) {
        MovieTicket t1 = new MovieTicket("Matrix", 15, 12.0);
        check("Title, seat and price are saved",
                t1.getMovieTitle().equals("Matrix") && t1.getSeatNumber() == 15 && t1.getPrice() == 12.0);

        MovieTicket t2 = new MovieTicket("Tenet", 20);
        check("Default price is 10.0", t2.getPrice() == 10.0);

        check("Booking works once", t1.book() && !t1.book() && !t1.isAvailable());
        check("Cancel booking restores availability", t1.cancelBooking() && t1.isAvailable());

        t2.applyDiscount(20);
        check("20% discount on 10.0 gives 8.0", t2.getPrice() == 8.0);

        check("Static ID increases", t2.getId() > t1.getId());

        MovieTicket minSeat = new MovieTicket("EdgeMin", 1, 1.0);
        MovieTicket maxSeat = new MovieTicket("EdgeMax", 200, 1.0);
        check("Boundary seats 1 and 200 are accepted",
                minSeat.getSeatNumber() == 1 && maxSeat.getSeatNumber() == 200);

        Cinema emptyCinema = new Cinema(2);
        check("Empty cinema returns 0.0 average and false on remove",
                emptyCinema.averagePrice() == 0.0 && !emptyCinema.removeById(1));

        Cinema fullCinema = new Cinema(1);
        check("Full cinema rejects second ticket", fullCinema.add(t1) && !fullCinema.add(t2));

        try {
            new MovieTicket("", 10, 10.0);
            check("Empty title is rejected", false);
        } catch (IllegalArgumentException e) {
            check("Empty title is rejected", true);
        }

        try {
            new MovieTicket("BadSeat", 0, 10.0);
            check("Seat 0 is rejected", false);
        } catch (IllegalArgumentException e) {
            check("Seat 0 is rejected", true);
        }

        try {
            t1.setPrice(-5);
            check("Negative price is rejected", false);
        } catch (IllegalArgumentException e) {
            check("Negative price is rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        if (ok) {
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name);
        }
    }
}
