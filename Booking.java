package booking;

public class Booking {

    public int calculatePrice(int tickets) {

        int price = 150;

        int total = tickets * price;

        return total;
    }
}