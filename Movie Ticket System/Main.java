public class Main {
    public static void main(String[] args) {
        MovieTicket ticket = new MovieTicket("T-33", "The Launch", "19:30", "C7", 25.0);
        ticket.changePrice(28.0);
        ticket.bookTicket("Kwame Adu");
        boolean priceChangedAfterBooking = ticket.changePrice(30.0);

        System.out.println("Booked? " + ticket.isBooked());
        System.out.println("Price changed after booking? " + priceChangedAfterBooking);
    }
}
