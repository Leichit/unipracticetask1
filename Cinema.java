public class Cinema {
    private MovieTicket[] tickets;
    private int count;

    public Cinema(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.tickets = new MovieTicket[capacity];
        this.count = 0;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return tickets.length;
    }

    public boolean add(MovieTicket ticket) {
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket cannot be null");
        }
        if (count >= tickets.length) {
            return false;
        }
        tickets[count] = ticket;
        count++;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (tickets[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    tickets[j] = tickets[j + 1];
                }
                tickets[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public MovieTicket findById(int id) {
        for (int i = 0; i < count; i++) {
            if (tickets[i].getId() == id) {
                return tickets[i];
            }
        }
        return null;
    }

    public MovieTicket[] findByMovie(String movieTitle) {
        if (movieTitle == null) {
            return new MovieTicket[0];
        }
        int matches = 0;
        for (int i = 0; i < count; i++) {
            if (tickets[i].getMovieTitle().equalsIgnoreCase(movieTitle.trim())) {
                matches++;
            }
        }
        MovieTicket[] result = new MovieTicket[matches];
        int index = 0;
        for (int i = 0; i < count; i++) {
            if (tickets[i].getMovieTitle().equalsIgnoreCase(movieTitle.trim())) {
                result[index] = tickets[i];
                index++;
            }
        }
        return result;
    }

    public double averagePrice() {
        if (count == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum = sum + tickets[i].getPrice();
        }
        return sum / count;
    }

    public MovieTicket[] getAvailableTickets() {
        int availableCount = 0;
        for (int i = 0; i < count; i++) {
            if (tickets[i].isAvailable()) {
                availableCount++;
            }
        }
        MovieTicket[] result = new MovieTicket[availableCount];
        int index = 0;
        for (int i = 0; i < count; i++) {
            if (tickets[i].isAvailable()) {
                result[index] = tickets[i];
                index++;
            }
        }
        return result;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("Cinema is empty.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(tickets[i]);
        }
    }
}
