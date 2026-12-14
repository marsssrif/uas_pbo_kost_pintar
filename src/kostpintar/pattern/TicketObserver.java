package kostpintar.pattern;

import kostpintar.model.MaintenanceTicket;

/**
 * Observer interface untuk menerima notifikasi perubahan status tiket perawatan.
 */
public interface TicketObserver {
    void onTicketStatusUpdated(MaintenanceTicket ticket, String oldStatus, String newStatus);
}
