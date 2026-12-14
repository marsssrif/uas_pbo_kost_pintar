package kostpintar.model;

import kostpintar.pattern.TicketObserver;

/**
 * Merepresentasikan penghuni kos (Tenant) yang dapat menyewa kamar dan memantau tiket perawatan.
 */
public class Tenant extends User implements TicketObserver {
    private String originCity;
    private String emergencyContact;

    public Tenant(String userId, String name, String phone, String originCity, String emergencyContact) {
        super(userId, name, phone);
        setOriginCity(originCity);
        setEmergencyContact(emergencyContact);
    }

    public String getOriginCity() {
        return originCity;
    }

    public void setOriginCity(String originCity) {
        this.originCity = (originCity == null || originCity.trim().isEmpty()) ? "-" : originCity.trim();
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = (emergencyContact == null || emergencyContact.trim().isEmpty()) ? "-" : emergencyContact.trim();
    }

    @Override
    public String getRole() {
        return "Penghuni";
    }

    @Override
    public void onTicketStatusUpdated(MaintenanceTicket ticket, String oldStatus, String newStatus) {
        System.out.printf("  [Notifikasi Penghuni - %s] Tiket %s (Kamar %s) berubah status: %s -> %s%n",
                getName(), ticket.getTicketId(), ticket.getRoom().getRoomNumber(), oldStatus, newStatus);
    }
}
