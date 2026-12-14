package kostpintar.model;

/**
 * Item rincian biaya di dalam sebuah tagihan bulanan.
 */
public class InvoiceItem {
    private final String description;
    private final double amount;

    public InvoiceItem(String description, double amount) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Deskripsi item tagihan tidak boleh kosong.");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Nominal item tagihan tidak boleh negatif.");
        }
        this.description = description.trim();
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }
}
