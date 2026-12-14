package kostpintar.pattern;

/**
 * Implementasi pembayaran tunai langsung ke pengelola kos.
 */
public class CashPayment implements PaymentMethod {
    @Override
    public boolean pay(double amount) {
        if (amount <= 0) {
            return false;
        }
        System.out.printf("  [Tunai] Pembayaran sebesar Rp %,.0f diterima secara tunai.%n", amount);
        return true;
    }

    @Override
    public String getMethodName() {
        return "Tunai";
    }
}
