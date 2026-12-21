
package gateway;

public interface PaymentGateway {

    boolean processPayment(String bookingId, double amount);
}
