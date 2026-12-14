package kostpintar.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Tagihan bulanan kos yang memiliki rincian item tagihan (Composition).
 */
public class MonthlyInvoice {
    private final String invoiceId;
    private final LeaseContract contract;
    private final String billingMonth;
    private final List<InvoiceItem> items;
    private boolean paid;
    private String paymentMethodUsed;

    public MonthlyInvoice(String invoiceId, LeaseContract contract, String billingMonth) {
        if (contract == null) {
            throw new IllegalArgumentException("Kontrak sewa tidak boleh null.");
        }
        this.invoiceId = invoiceId;
        this.contract = contract;
        this.billingMonth = billingMonth;
        this.items = new ArrayList<>();
        this.paid = false;
        this.paymentMethodUsed = "-";
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public LeaseContract getContract() {
        return contract;
    }

    public String getBillingMonth() {
        return billingMonth;
    }

    public List<InvoiceItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public boolean isPaid() {
        return paid;
    }

    public String getPaymentMethodUsed() {
        return paymentMethodUsed;
    }

    public void addItem(String description, double amount) {
        items.add(new InvoiceItem(description, amount));
    }

    public double calculateTotal() {
        double total = 0;
        for (InvoiceItem item : items) {
            total += item.getAmount();
        }
        return total;
    }

    public void markAsPaid(String methodName) {
        this.paid = true;
        this.paymentMethodUsed = methodName;
    }

    public void printReceipt() {
        System.out.println("------------------------------------------------------------");
        System.out.printf("TAGIHAN #%s | Bulan: %s | Status: %s%n",
                invoiceId, billingMonth, paid ? "LUNAS (" + paymentMethodUsed + ")" : "BELUM LUNAS");
        System.out.printf("Penghuni : %s | Kamar %s (%s)%n",
                contract.getTenant().getName(),
                contract.getRoom().getRoomNumber(),
                contract.getRoom().getRoomType());
        System.out.println("Rincian:");
        for (InvoiceItem item : items) {
            System.out.printf("  - %-36s : Rp %,10.0f%n", item.getDescription(), item.getAmount());
        }
        System.out.printf("TOTAL TAGIHAN                          : Rp %,10.0f%n", calculateTotal());
        System.out.println("------------------------------------------------------------");
    }
}
