package kostpintar.pattern;

/**
 * Implementasi pembayaran melalui transfer bank / Virtual Account.
 */
public class BankTransferPayment implements PaymentMethod {
    private final String bankName;
    private final String accountNumber;

    public BankTransferPayment(String bankName, String accountNumber) {
        this.bankName = bankName;
        this.accountNumber = accountNumber;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0) {
            return false;
        }
        System.out.printf("  [Transfer %s - %s] Pembayaran Rp %,.0f berhasil dikonfirmasi.%n",
                bankName, accountNumber, amount);
        return true;
    }

    @Override
    public String getMethodName() {
        return "Transfer " + bankName;
    }
}
