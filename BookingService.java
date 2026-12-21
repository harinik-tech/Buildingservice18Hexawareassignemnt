
package service;

import dao.BookingDao;
import gateway.PaymentGateway;
import model.Booking;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class BookingService {

    private final BookingDao bookingDao;
    private final PaymentGateway paymentGateway;

    private static final int TOTAL_SEATS = 50;

    public BookingService(BookingDao bookingDao,
                          PaymentGateway paymentGateway) {

        this.bookingDao = bookingDao;
        this.paymentGateway = paymentGateway;
    }

    // Check seat availability
    public boolean isSeatAvailable(LocalDate travelDate, int seats) {

        if (seats <= 0 || seats > TOTAL_SEATS) {
            return false;
        }

        int bookedSeats = bookingDao.countBookedSeats(travelDate);

        return bookedSeats + seats <= TOTAL_SEATS;
    }

    // Create a booking
    public Booking createBooking(Booking booking) {

        if (!isSeatAvailable(booking.getTravelDate(),
                             booking.getSeats())) {

            throw new IllegalStateException(
                "Seats are not available"
            );
        }

        boolean paymentStatus =
                paymentGateway.processPayment(
                    booking.getBookingId(),
                    booking.getAmount()
                );

        if (!paymentStatus) {
            throw new IllegalStateException(
                "Payment failed"
            );
        }

        return bookingDao.save(booking);
    }

    // Find booking using Optional
    public Optional<Booking> getBookingById(String bookingId) {

        return bookingDao.findById(bookingId);
    }

    // Get all bookings
    public List<Booking> getAllBookings() {

        return bookingDao.findAll();
    }

    // Filter bookings using Stream
    public List<Booking> getBookingsByCustomerName(String customerName) {

        return bookingDao.findAll()
                .stream()
                .filter(booking ->
                    booking.getCustomerName()
                           .equalsIgnoreCase(customerName))
                .collect(Collectors.toList());
    }
}
