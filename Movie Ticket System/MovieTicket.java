public class MovieTicket {
    private final String ticketId;
    private final String movieName;
    private final String showTime;
    private final String seatNumber;
    private double price;
    private boolean isBooked;

    public MovieTicket(String ticketId, String movieName, String showTime, String seatNumber, double price) {
        this.ticketId = ticketId;
        this.movieName = movieName;
        this.showTime = showTime;
        this.seatNumber = seatNumber;
        this.price = price;
        this.isBooked = false;
    }

    public boolean bookTicket(String customerName) {
        if (isBooked) {
            return false;
        }
        isBooked = true;
        return true;
    }

    public void cancelBooking() {
        isBooked = false;
    }

    public boolean changePrice(double newPrice) {
        if (isBooked || newPrice <= 0) {
            return false;
        }
        price = newPrice;
        return true;
    }

    public boolean isBooked() {
        return isBooked;
    }
}
