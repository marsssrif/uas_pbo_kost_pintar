package kostpintar.model;

import kostpintar.pattern.TicketObserver;

/**
 * Merepresentasikan pemilik kos yang mengelola properti dan memantau laporan perawatan.
 */
public class Owner extends User implements TicketObserver {
    private String propertyName;

    public Owner(String userId, String name, String phone, String propertyName) {
        super(userId, name, phone);
        this.propertyName = propertyName;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    @Override
    public String getRole() {
        return "Pemilik Kos";
    }

    @Override
    public void onTicketStatusUpdated(MaintenanceTicket ticket, String oldStatus, String newStatus) {
        System.out.printf("  [Notifikasi Pemilik - %s] Tiket %s (Kamar %s): %s -> %s | Keluhan: %s%n",
                getName(), ticket.getTicketId(), ticket.getRoom().getRoomNumber(),
                oldStatus, newStatus, ticket.getIssueDescription());
    }
}
