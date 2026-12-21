
package dao;

import model.Booking;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BookingDao {

    Booking save(Booking booking);

    Optional<Booking> findById(String bookingId);

    List<Booking> findAll();

    int countBookedSeats(LocalDate travelDate);
}
