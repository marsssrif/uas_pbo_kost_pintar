package kostpintar.pattern;

/**
 * Implementasi pembayaran digital menggunakan QRIS.
 */
public class QrisPayment implements PaymentMethod {
    private final String merchantId;

    public QrisPayment(String merchantId) {
        this.merchantId = merchantId;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0) {
            return false;
        }
        System.out.printf("  [QRIS - %s] Scan berhasil! Pembayaran Rp %,.0f terverifikasi instan.%n",
                merchantId, amount);
        return true;
    }

    @Override
    public String getMethodName() {
        return "QRIS (" + merchantId + ")";
    }
}
