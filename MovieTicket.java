public class MovieTicket {
    private static int nextId = 1;

    private final int id;
    private String movieTitle;
    private int seatNumber;
    private double price;
    private boolean booked;

    public MovieTicket(String movieTitle, int seatNumber, double price) {
        this.id = nextId;
        nextId++;
        setMovieTitle(movieTitle);
        setSeatNumber(seatNumber);
        setPrice(price);
        this.booked = false;
    }

    public MovieTicket(String movieTitle, int seatNumber) {
        this(movieTitle, seatNumber, 10.0);
    }

    public int getId() {
        return id;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setMovieTitle(String movieTitle) {
        if (movieTitle == null || movieTitle.trim().isEmpty()) {
            throw new IllegalArgumentException("Movie title cannot be empty");
        }
        this.movieTitle = movieTitle.trim();
    }

    public void setSeatNumber(int seatNumber) {
        if (seatNumber <= 0 || seatNumber > 200) {
            throw new IllegalArgumentException("Seat number must be between 1 and 200");
        }
        this.seatNumber = seatNumber;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.price = price;
    }

    public boolean book() {
        if (booked) {
            return false;
        }
        booked = true;
        return true;
    }

    public boolean cancelBooking() {
        if (!booked) {
            return false;
        }
        booked = false;
        return true;
    }

    public void applyDiscount(double percent) {
        if (percent <= 0 || percent >= 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        price = price - (price * percent / 100.0);
    }

    public boolean isAvailable() {
        return !booked;
    }

    @Override
    public String toString() {
        return "MovieTicket #" + id +
                " | movie: " + movieTitle +
                " | seat: " + seatNumber +
                " | price: " + price +
                " | booked: " + booked;
    }
}
