package kostpintar.model;

import java.util.ArrayList;
import java.util.List;
import kostpintar.pattern.TicketObserver;

/**
 * Tiket laporan kerusakan/perawatan fasilitas kos (Association & Observer Subject).
 */
public class MaintenanceTicket {
    public static final String STATUS_OPEN = "OPEN";
    public static final String STATUS_IN_PROGRESS = "IN_PROGRESS";
    public static final String STATUS_RESOLVED = "RESOLVED";

    private final String ticketId;
    private final Room room;
    private final Tenant reporter;
    private Technician assignedTechnician;
    private final String issueDescription;
    private String status;
    private final List<TicketObserver> observers;

    public MaintenanceTicket(String ticketId, Room room, Tenant reporter, String issueDescription) {
        if (room == null || reporter == null) {
            throw new IllegalArgumentException("Kamar dan pelapor tidak boleh null.");
        }
        if (issueDescription == null || issueDescription.trim().isEmpty()) {
            throw new IllegalArgumentException("Deskripsi keluhan tidak boleh kosong.");
        }
        this.ticketId = ticketId;
        this.room = room;
        this.reporter = reporter;
        this.issueDescription = issueDescription.trim();
        this.status = STATUS_OPEN;
        this.observers = new ArrayList<>();
    }

    public String getTicketId() {
        return ticketId;
    }

    public Room getRoom() {
        return room;
    }

    public Tenant getReporter() {
        return reporter;
    }

    public Technician getAssignedTechnician() {
        return assignedTechnician;
    }

    public void setAssignedTechnician(Technician assignedTechnician) {
        this.assignedTechnician = assignedTechnician;
    }

    public String getIssueDescription() {
        return issueDescription;
    }

    public String getStatus() {
        return status;
    }

    public void addObserver(TicketObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void updateStatus(String newStatus) {
        String oldStatus = this.status;
        this.status = newStatus;
        notifyObservers(oldStatus, newStatus);
    }

    private void notifyObservers(String oldStatus, String newStatus) {
        for (TicketObserver observer : observers) {
            observer.onTicketStatusUpdated(this, oldStatus, newStatus);
        }
    }

    public String getSummary() {
        String techName = (assignedTechnician == null) ? "Belum ditugaskan" : assignedTechnician.getName();
        return String.format("[%s] %s | Kamar %s | Pelapor: %s | Teknisi: %s | Keluhan: %s",
                status, ticketId, room.getRoomNumber(), reporter.getName(), techName, issueDescription);
    }
}
