package kostpintar.model;

import java.time.LocalDate;

/**
 * Merepresentasikan kontrak sewa kamar antara penghuni dan kamar (Aggregation).
 */
public class LeaseContract {
    private final String contractId;
    private final Tenant tenant;
    private final Room room;
    private final LocalDate startDate;
    private final int durationMonths;
    private boolean active;

    public LeaseContract(String contractId, Tenant tenant, Room room, LocalDate startDate, int durationMonths) {
        if (tenant == null || room == null) {
            throw new IllegalArgumentException("Penghuni dan kamar wajib diisi.");
        }
        if (durationMonths <= 0) {
            throw new IllegalArgumentException("Durasi sewa minimal 1 bulan.");
        }
        this.contractId = contractId;
        this.tenant = tenant;
        this.room = room;
        this.startDate = startDate;
        this.durationMonths = durationMonths;
        this.active = true;
        this.room.setOccupied(true);
    }

    public String getContractId() {
        return contractId;
    }

    public Tenant getTenant() {
        return tenant;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public boolean isActive() {
        return active;
    }

    public void terminate() {
        this.active = false;
        this.room.setOccupied(false);
    }

    public String getSummary() {
        String status = active ? "AKTIF" : "SELESAI";
        return String.format("[%s] Kontrak %s | Penghuni: %s | Kamar %s (%s) | Mulai: %s (%d bln)",
                status, contractId, tenant.getName(), room.getRoomNumber(),
                room.getRoomType(), startDate, durationMonths);
    }
}
