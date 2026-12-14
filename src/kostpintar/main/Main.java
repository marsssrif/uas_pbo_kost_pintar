package kostpintar.main;

import java.util.Scanner;
import kostpintar.model.BoardingHouse;
import kostpintar.model.LeaseContract;
import kostpintar.model.MaintenanceTicket;
import kostpintar.model.MonthlyInvoice;
import kostpintar.model.Owner;
import kostpintar.model.Room;
import kostpintar.model.Technician;
import kostpintar.model.Tenant;
import kostpintar.pattern.BankTransferPayment;
import kostpintar.pattern.CashPayment;
import kostpintar.pattern.FlatUtilityStrategy;
import kostpintar.pattern.MeteredUtilityStrategy;
import kostpintar.pattern.PaymentMethod;
import kostpintar.pattern.QrisPayment;
import kostpintar.pattern.RoomFactory;
import kostpintar.pattern.UtilityBillingStrategy;
import kostpintar.service.KostManagementService;

/**
 * Entry point aplikasi CLI Kost Pintar - Sistem Manajemen Operasional, Tagihan,
 * dan Perawatan Kos.
 */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        KostManagementService service = initializeSampleData();

        boolean running = true;
        while (running) {
            printMenu(service.getBoardingHouse().getName());
            int choice = readInt("Pilih menu: ");
            try {
                switch (choice) {
                    case 1:
                        showRoomsAndContracts(service);
                        break;
                    case 2:
                        handleCheckIn(service);
                        break;
                    case 3:
                        handleCheckOut(service);
                        break;
                    case 4:
                        handleGenerateInvoice(service);
                        break;
                    case 5:
                        handlePayInvoice(service);
                        break;
                    case 6:
                        showAllInvoices(service);
                        break;
                    case 7:
                        handleCreateTicket(service);
                        break;
                    case 8:
                        handleUpdateTicket(service);
                        break;
                    case 9:
                        service.demonstrateDynamicDispatch();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Terima kasih telah menggunakan Kost Pintar!");
                        break;
                    default:
                        System.out.println("Pilihan menu tidak valid.");
                }
            } catch (Exception e) {
                System.out.println("[Error] " + e.getMessage());
            }
        }
        SCANNER.close();
    }

    private static KostManagementService initializeSampleData() {
        Owner owner = new Owner("OWN-001", "Marsha Brians", "081234567890", "Kost Pintar");
        BoardingHouse kost = new BoardingHouse("Kost Pintar", "Jl. Teknik Informatika No. 31, Surabaya");

        kost.addRoom(RoomFactory.createRoom("STANDARD", "A101", 1, 750000));
        kost.addRoom(RoomFactory.createRoom("STANDARD", "A102", 1, 750000));
        kost.addRoom(RoomFactory.createRoom("DELUXE", "B201", 2, 1200000));
        kost.addRoom(RoomFactory.createRoom("DELUXE", "B202", 2, 1200000));
        kost.addRoom(RoomFactory.createRoom("VIP", "C301", 3, 1800000));
        kost.addRoom(RoomFactory.createRoom("VIP", "C302", 3, 1800000));

        KostManagementService service = new KostManagementService(kost, owner);
        service.addTechnician(new Technician("TEC-001", "Pak Budi", "081298765432", "Listrik & AC"));
        service.addTechnician(new Technician("TEC-002", "Mas Andi", "081311223344", "Plumbing & Bangunan"));

        Tenant t1 = service.registerTenant("Raka Pratama", "085611112222", "Malang", "085699998888");
        Tenant t2 = service.registerTenant("Sinta Dewi", "085733334444", "Sidoarjo", "085788887777");

        LeaseContract c1 = service.checkInTenant(t1, "A101", 6);
        service.checkInTenant(t2, "B201", 12);

        service.generateMonthlyInvoice(
                c1.getContractId(),
                "November 2026",
                new FlatUtilityStrategy(150000),
                0, 0, 50000, 30000);

        service.createMaintenanceTicket("B201", t2, "AC kamar kurang dingin saat malam");
        return service;
    }

    private static void printMenu(String kostName) {
        System.out.println("\n============================================================");
        System.out.println("  " + kostName + " - Manajemen Operasional, Tagihan & Perawatan");
        System.out.println("============================================================");
        System.out.println("1. Lihat Daftar Kamar & Kontrak Sewa");
        System.out.println("2. Check-in Penghuni Baru (Sewa Kamar)");
        System.out.println("3. Check-out Penghuni (Akhiri Kontrak)");
        System.out.println("4. Buat Tagihan Bulanan (Strategy Utilitas)");
        System.out.println("5. Bayar Tagihan Bulanan (Strategy Pembayaran)");
        System.out.println("6. Lihat Semua Tagihan");
        System.out.println("7. Buat Tiket Komplain / Perawatan (Observer)");
        System.out.println("8. Proses / Selesaikan Tiket Perawatan (Observer)");
        System.out.println("9. Demo Polymorphism (Dynamic Dispatch)");
        System.out.println("0. Keluar");
        System.out.println("============================================================");
    }

    private static void showRoomsAndContracts(KostManagementService service) {
        System.out.println("\n--- DAFTAR KAMAR " + service.getBoardingHouse().getName().toUpperCase() + " ---");
        for (Room room : service.getBoardingHouse().getRooms()) {
            System.out.println("  " + room.getSummary());
        }
        System.out.println("\n--- DAFTAR KONTRAK SEWA ---");
        if (service.getContracts().isEmpty()) {
            System.out.println("  Belum ada kontrak sewa.");
            return;
        }
        for (LeaseContract c : service.getContracts()) {
            System.out.println("  " + c.getSummary());
        }
    }

    private static void handleCheckIn(KostManagementService service) {
        System.out.println("\n--- CHECK-IN PENGHUNI BARU ---");
        System.out.println("Kamar tersedia:");
        for (Room r : service.getBoardingHouse().getAvailableRooms()) {
            System.out.println("  " + r.getSummary());
        }
        if (service.getBoardingHouse().getAvailableRooms().isEmpty()) {
            System.out.println("Semua kamar sedang terisi.");
            return;
        }
        String name = readString("Nama Penghuni      : ");
        String phone = readString("No. HP             : ");
        String city = readString("Kota Asal          : ");
        String emergency = readString("Kontak Darurat     : ");
        String roomNumber = readString("Pilih Nomor Kamar  : ");
        int duration = readInt("Durasi Sewa (bulan): ");

        Tenant tenant = service.registerTenant(name, phone, city, emergency);
        LeaseContract contract = service.checkInTenant(tenant, roomNumber, duration);
        System.out.println("Check-in berhasil! " + contract.getSummary());
    }

    private static void handleCheckOut(KostManagementService service) {
        System.out.println("\n--- CHECK-OUT PENGHUNI ---");
        boolean hasActive = false;
        for (LeaseContract c : service.getContracts()) {
            if (c.isActive()) {
                System.out.println("  " + c.getSummary());
                hasActive = true;
            }
        }
        if (!hasActive) {
            System.out.println("  Tidak ada kontrak aktif saat ini.");
            return;
        }
        String contractId = readString("Masukkan ID Kontrak yang akan diakhiri: ");
        if (contractId.isEmpty()) {
            System.out.println("Check-out dibatalkan.");
            return;
        }
        service.checkOutContract(contractId);
        System.out.println("Kontrak " + contractId + " berhasil diakhiri. Kamar kini tersedia kembali.");
    }

    private static void handleGenerateInvoice(KostManagementService service) {
        System.out.println("\n--- BUAT TAGIHAN BULANAN ---");
        boolean hasActive = false;
        for (LeaseContract c : service.getContracts()) {
            if (c.isActive()) {
                System.out.println("  " + c.getSummary());
                hasActive = true;
            }
        }
        if (!hasActive) {
            System.out.println("  Tidak ada kontrak aktif untuk dibuatkan tagihan.");
            return;
        }
        String contractId = readString("ID Kontrak Aktif : ");
        if (contractId.isEmpty()) {
            System.out.println("Pembuatan tagihan dibatalkan.");
            return;
        }
        LeaseContract targetContract = service.findContractById(contractId);
        if (targetContract == null || !targetContract.isActive()) {
            System.out.println("Kontrak aktif dengan ID " + contractId + " tidak ditemukan.");
            return;
        }
        String month = readString("Bulan Tagihan    : ");

        System.out.println("Pilih Strategi Utilitas:");
        System.out.println("  1. Tarif Flat (Rp 150.000/bulan)");
        System.out.println("  2. Tarif Meteran (Rp 1.500/kWh & Rp 10.000/m3)");
        int stratChoice = readInt("Pilihan (1/2)    : ");

        UtilityBillingStrategy strategy;
        int kwh = 0;
        int m3 = 0;
        if (stratChoice == 2) {
            strategy = new MeteredUtilityStrategy(1500, 10000);
            kwh = readInt("Pemakaian Listrik (kWh): ");
            m3 = readInt("Pemakaian Air (m3)     : ");
        } else {
            strategy = new FlatUtilityStrategy(150000);
        }

        double laundry = readDouble("Biaya Laundry (0 jika tidak ada): ");
        double parking = readDouble("Biaya Parkir  (0 jika tidak ada): ");

        MonthlyInvoice invoice = service.generateMonthlyInvoice(
                contractId, month, strategy, kwh, m3, laundry, parking);
        System.out.println("Tagihan berhasil dibuat:");
        invoice.printReceipt();
    }

    private static void handlePayInvoice(KostManagementService service) {
        System.out.println("\n--- BAYAR TAGIHAN BULANAN ---");
        int unpaidCount = 0;
        for (MonthlyInvoice inv : service.getInvoices()) {
            if (!inv.isPaid()) {
                inv.printReceipt();
                unpaidCount++;
            }
        }
        if (unpaidCount == 0) {
            System.out.println("  Semua tagihan sudah lunas. Tidak ada tagihan yang perlu dibayar.");
            return;
        }
        String invoiceId = readString("Masukkan ID Tagihan: ");
        if (invoiceId.isEmpty()) {
            System.out.println("Pembayaran dibatalkan.");
            return;
        }
        MonthlyInvoice target = service.findInvoiceById(invoiceId);
        if (target == null) {
            System.out.println("Tagihan " + invoiceId + " tidak ditemukan.");
            return;
        }
        if (target.isPaid()) {
            System.out.println("Tagihan " + invoiceId + " sudah lunas.");
            return;
        }
        System.out.println("Pilih Metode Pembayaran:");
        System.out.println("  1. Tunai");
        System.out.println("  2. QRIS");
        System.out.println("  3. Transfer Bank (BCA)");
        int payChoice = readInt("Pilihan (1-3): ");

        PaymentMethod method;
        if (payChoice == 2) {
            method = new QrisPayment("KOST-PINTAR-QR");
        } else if (payChoice == 3) {
            method = new BankTransferPayment("BCA", "8800123456");
        } else {
            method = new CashPayment();
        }

        if (service.processInvoicePayment(invoiceId, method)) {
            System.out.println("Status tagihan " + invoiceId + " kini LUNAS.");
        }
    }

    private static void showAllInvoices(KostManagementService service) {
        System.out.println("\n--- DAFTAR SEMUA TAGIHAN ---");
        if (service.getInvoices().isEmpty()) {
            System.out.println("  Belum ada tagihan.");
            return;
        }
        for (MonthlyInvoice inv : service.getInvoices()) {
            inv.printReceipt();
        }
    }

    private static void handleCreateTicket(KostManagementService service) {
        System.out.println("\n--- BUAT TIKET KOMPLAIN / PERAWATAN ---");
        if (service.getTenants().isEmpty()) {
            System.out.println("  Belum ada penghuni terdaftar.");
            return;
        }
        for (Tenant t : service.getTenants()) {
            System.out.println("  " + t.getProfileSummary());
        }
        String tenantId = readString("ID Penghuni Pelapor : ");
        Tenant reporter = service.findTenantById(tenantId);
        if (reporter == null) {
            System.out.println("Penghuni tidak ditemukan.");
            return;
        }
        String roomNumber = readString("Nomor Kamar         : ");
        String issue = readString("Deskripsi Keluhan   : ");

        MaintenanceTicket ticket = service.createMaintenanceTicket(roomNumber, reporter, issue);
        System.out.println("Tiket berhasil dibuat: " + ticket.getSummary());
    }

    private static void handleUpdateTicket(KostManagementService service) {
        System.out.println("\n--- PROSES / SELESAIKAN TIKET PERAWATAN ---");
        if (service.getTickets().isEmpty()) {
            System.out.println("  Belum ada tiket perawatan.");
            return;
        }
        boolean hasPending = false;
        for (MaintenanceTicket t : service.getTickets()) {
            System.out.println("  " + t.getSummary());
            if (!MaintenanceTicket.STATUS_RESOLVED.equals(t.getStatus())) {
                hasPending = true;
            }
        }
        if (!hasPending) {
            System.out.println("  Semua tiket perawatan sudah selesai (RESOLVED).");
            return;
        }
        String ticketId = readString("Masukkan ID Tiket: ");
        MaintenanceTicket ticket = service.findTicketById(ticketId);
        if (ticket == null) {
            System.out.println("Tiket tidak ditemukan.");
            return;
        }

        if (MaintenanceTicket.STATUS_OPEN.equals(ticket.getStatus())) {
            System.out.println("Daftar Teknisi:");
            for (Technician tech : service.getTechnicians()) {
                System.out.println("  " + tech.getProfileSummary());
            }
            String techId = readString("Pilih ID Teknisi untuk ditugaskan: ");
            Technician tech = service.findTechnicianById(techId);
            if (tech == null) {
                System.out.println("Teknisi tidak ditemukan.");
                return;
            }
            System.out.println("Memulai pengerjaan tiket...");
            service.startTicketRepair(ticketId, tech);
        } else if (MaintenanceTicket.STATUS_IN_PROGRESS.equals(ticket.getStatus())) {
            System.out.println("Menyelesaikan tiket perbaikan...");
            service.resolveTicket(ticketId);
        } else {
            System.out.println("Tiket ini sudah berstatus RESOLVED.");
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }
}
