public class PremiumMovieTicket extends MovieTicket {
    private double loyaltyDiscount;

    public PremiumMovieTicket(int seatNumber, int screenId, double ticketPrice, String movieTitle, double loyaltyDiscount) {
        super(seatNumber, screenId, ticketPrice, movieTitle);
        this.loyaltyDiscount = loyaltyDiscount;
    }

    double getDiscountedPrice() {
        return ticketPrice - loyaltyDiscount;
    }
}
