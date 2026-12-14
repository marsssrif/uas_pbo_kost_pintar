package kostpintar.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kostpintar.model.BoardingHouse;
import kostpintar.model.LeaseContract;
import kostpintar.model.MaintenanceTicket;
import kostpintar.model.MonthlyInvoice;
import kostpintar.model.Owner;
import kostpintar.model.Room;
import kostpintar.model.Technician;
import kostpintar.model.Tenant;
import kostpintar.model.User;
import kostpintar.pattern.PaymentMethod;
import kostpintar.pattern.UtilityBillingStrategy;

/**
 * Service utama yang mengelola 3 alur bisnis Kost Pintar:
 * 1. Operasional Kamar & Kontrak Sewa
 * 2. Utilitas, Tagihan Bulanan & Pembayaran
 * 3. Pelaporan & Penanganan Tiket Perawatan
 */
public class KostManagementService {
    private final BoardingHouse boardingHouse;
    private final Owner owner;
    private final List<Tenant> tenants;
    private final List<Technician> technicians;
    private final List<LeaseContract> contracts;
    private final List<MonthlyInvoice> invoices;
    private final List<MaintenanceTicket> tickets;

    private int tenantCounter = 1;
    private int contractCounter = 1;
    private int invoiceCounter = 1;
    private int ticketCounter = 1;

    public KostManagementService(BoardingHouse boardingHouse, Owner owner) {
        this.boardingHouse = boardingHouse;
        this.owner = owner;
        this.tenants = new ArrayList<>();
        this.technicians = new ArrayList<>();
        this.contracts = new ArrayList<>();
        this.invoices = new ArrayList<>();
        this.tickets = new ArrayList<>();
    }

    public BoardingHouse getBoardingHouse() {
        return boardingHouse;
    }

    public Owner getOwner() {
        return owner;
    }

    public void addTechnician(Technician technician) {
        technicians.add(technician);
    }

    public List<Technician> getTechnicians() {
        return Collections.unmodifiableList(technicians);
    }

    public List<Tenant> getTenants() {
        return Collections.unmodifiableList(tenants);
    }

    public List<LeaseContract> getContracts() {
        return Collections.unmodifiableList(contracts);
    }

    public List<MonthlyInvoice> getInvoices() {
        return Collections.unmodifiableList(invoices);
    }

    public List<MaintenanceTicket> getTickets() {
        return Collections.unmodifiableList(tickets);
    }

    public Tenant registerTenant(String name, String phone, String originCity, String emergencyContact) {
        String id = String.format("TNT-%03d", tenantCounter++);
        Tenant tenant = new Tenant(id, name, phone, originCity, emergencyContact);
        tenants.add(tenant);
        return tenant;
    }

    // ALUR BISNIS 1: Operasional Kamar & Kontrak Sewa (Check-in & Check-out)
    public LeaseContract checkInTenant(Tenant tenant, String roomNumber, int durationMonths) {
        Room room = boardingHouse.findRoomByNumber(roomNumber);
        if (room == null) {
            throw new IllegalArgumentException("Kamar " + roomNumber + " tidak ditemukan.");
        }
        if (room.isOccupied()) {
            throw new IllegalStateException("Kamar " + roomNumber + " sedang terisi.");
        }
        String contractId = String.format("CTR-%03d", contractCounter++);
        LeaseContract contract = new LeaseContract(contractId, tenant, room, LocalDate.now(), durationMonths);
        contracts.add(contract);
        return contract;
    }

    public void checkOutContract(String contractId) {
        LeaseContract contract = findContractById(contractId);
        if (contract == null) {
            throw new IllegalArgumentException("Kontrak " + contractId + " tidak ditemukan.");
        }
        if (!contract.isActive()) {
            throw new IllegalStateException("Kontrak " + contractId + " sudah berakhir.");
        }
        contract.terminate();
    }

    // ALUR BISNIS 2: Pencatatan Utilitas, Generate Tagihan Bulanan & Pembayaran
    public MonthlyInvoice generateMonthlyInvoice(
            String contractId,
            String billingMonth,
            UtilityBillingStrategy billingStrategy,
            int electricityKwh,
            int waterCubicMeters,
            double laundryFee,
            double parkingFee) {
        LeaseContract contract = findContractById(contractId);
        if (contract == null || !contract.isActive()) {
            throw new IllegalArgumentException("Kontrak aktif dengan ID " + contractId + " tidak ditemukan.");
        }
        String invoiceId = String.format("INV-%03d", invoiceCounter++);
        MonthlyInvoice invoice = new MonthlyInvoice(invoiceId, contract, billingMonth);

        double roomRent = contract.getRoom().calculateMonthlyRent();
        invoice.addItem("Sewa Kamar " + contract.getRoom().getRoomNumber() + " (" + contract.getRoom().getRoomType() + ")", roomRent);

        double utilityCost = billingStrategy.calculateUtilityCost(electricityKwh, waterCubicMeters);
        invoice.addItem("Utilitas [" + billingStrategy.getStrategyName() + "]", utilityCost);

        if (laundryFee > 0) {
            invoice.addItem("Layanan Tambahan: Laundry", laundryFee);
        }
        if (parkingFee > 0) {
            invoice.addItem("Layanan Tambahan: Parkir", parkingFee);
        }

        invoices.add(invoice);
        return invoice;
    }

    public boolean processInvoicePayment(String invoiceId, PaymentMethod paymentMethod) {
        MonthlyInvoice invoice = findInvoiceById(invoiceId);
        if (invoice == null) {
            throw new IllegalArgumentException("Tagihan " + invoiceId + " tidak ditemukan.");
        }
        if (invoice.isPaid()) {
            throw new IllegalStateException("Tagihan " + invoiceId + " sudah lunas.");
        }
        double total = invoice.calculateTotal();
        boolean success = paymentMethod.pay(total);
        if (success) {
            invoice.markAsPaid(paymentMethod.getMethodName());
        }
        return success;
    }

    // ALUR BISNIS 3: Pelaporan Komplain & Penanganan Tiket Perawatan
    public MaintenanceTicket createMaintenanceTicket(String roomNumber, Tenant reporter, String issueDescription) {
        Room room = boardingHouse.findRoomByNumber(roomNumber);
        if (room == null) {
            throw new IllegalArgumentException("Kamar " + roomNumber + " tidak ditemukan.");
        }
        String ticketId = String.format("TKT-%03d", ticketCounter++);
        MaintenanceTicket ticket = new MaintenanceTicket(ticketId, room, reporter, issueDescription);
        ticket.addObserver(reporter);
        ticket.addObserver(owner);
        tickets.add(ticket);
        return ticket;
    }

    public void startTicketRepair(String ticketId, Technician technician) {
        MaintenanceTicket ticket = findTicketById(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Tiket " + ticketId + " tidak ditemukan.");
        }
        ticket.setAssignedTechnician(technician);
        ticket.updateStatus(MaintenanceTicket.STATUS_IN_PROGRESS);
    }

    public void resolveTicket(String ticketId) {
        MaintenanceTicket ticket = findTicketById(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Tiket " + ticketId + " tidak ditemukan.");
        }
        ticket.updateStatus(MaintenanceTicket.STATUS_RESOLVED);
    }

    public LeaseContract findContractById(String contractId) {
        for (LeaseContract c : contracts) {
            if (c.getContractId().equalsIgnoreCase(contractId)) {
                return c;
            }
        }
        return null;
    }

    public MonthlyInvoice findInvoiceById(String invoiceId) {
        for (MonthlyInvoice inv : invoices) {
            if (inv.getInvoiceId().equalsIgnoreCase(invoiceId)) {
                return inv;
            }
        }
        return null;
    }

    public MaintenanceTicket findTicketById(String ticketId) {
        for (MaintenanceTicket t : tickets) {
            if (t.getTicketId().equalsIgnoreCase(ticketId)) {
                return t;
            }
        }
        return null;
    }

    public Technician findTechnicianById(String userId) {
        for (Technician tech : technicians) {
            if (tech.getUserId().equalsIgnoreCase(userId)) {
                return tech;
            }
        }
        return null;
    }

    public Tenant findTenantById(String userId) {
        for (Tenant t : tenants) {
            if (t.getUserId().equalsIgnoreCase(userId)) {
                return t;
            }
        }
        return null;
    }

    /**
     * Demonstrasi eksplisit Dynamic Dispatch (Polymorphism) pada hierarki Room dan User.
     */
    public void demonstrateDynamicDispatch() {
        System.out.println("\n=== DEMO POLYMORPHISM (DYNAMIC DISPATCH) ===");
        System.out.println("1. Dynamic Dispatch pada List<Room> (memanggil calculateMonthlyRent() & getRoomType()):");
        for (Room room : boardingHouse.getRooms()) {
            System.out.printf("   - %s | Tipe Runtime: %-12s | Sewa: Rp %,.0f%n",
                    room.getRoomNumber(), room.getClass().getSimpleName(), room.calculateMonthlyRent());
        }

        System.out.println("\n2. Dynamic Dispatch pada List<User> (memanggil getRole() & getProfileSummary()):");
        List<User> allUsers = new ArrayList<>();
        allUsers.add(owner);
        allUsers.addAll(technicians);
        allUsers.addAll(tenants);
        for (User user : allUsers) {
            System.out.println("   - " + user.getProfileSummary());
        }
    }
}
