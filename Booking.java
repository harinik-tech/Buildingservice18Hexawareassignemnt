
package model;

import java.time.LocalDate;

public class Booking {

    private String bookingId;
    private String customerName;
    private LocalDate travelDate;
    private int seats;
    private double amount;

    public Booking(String bookingId, String customerName,
                   LocalDate travelDate, int seats, double amount) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.travelDate = travelDate;
        this.seats = seats;
        this.amount = amount;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public int getSeats() {
        return seats;
    }

    public double getAmount() {
        return amount;
    }
}
