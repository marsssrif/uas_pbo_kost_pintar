package kostpintar.pattern;

/**
 * Strategy interface untuk metode pembayaran tagihan kos.
 */
public interface PaymentMethod {
    boolean pay(double amount);

    String getMethodName();
}
