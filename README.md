# Kost Pintar — Sistem Manajemen Operasional, Tagihan, dan Perawatan Kos

Aplikasi Java Command Line Interface (CLI) untuk Ujian Akhir Semester (UAS) **Praktikum Pemrograman Berbasis Objek** — Politeknik Elektronika Negeri Surabaya (PENS).

- **Nama:** Marsha Rifky Febriansyah
- **NRP:** `3125600031`
- **Kelas / Program Studi:** 2 D4 Teknik Informatika A

---

## 3 Alur Bisnis Utama
1. **Operasional Kamar & Kontrak Sewa (*Check-in* & *Check-out*)**: Pengelolaan unit kamar (`StandardRoom`, `DeluxeRoom`, `VIPRoom`), pembuatan kontrak sewa (`LeaseContract`), dan sinkronisasi status hunian kamar (`occupied`) untuk mencegah *double-booking*.
2. **Pencatatan Utilitas, Tagihan Bulanan & Pembayaran**: Pembuatan tagihan (`MonthlyInvoice` + `InvoiceItem`) dengan pilihan skema tarif listrik/air (*Flat* vs *Meteran* per kWh/m3) serta pelunasan melalui Tunai, QRIS, atau Transfer Bank.
3. **Pelaporan Komplain & Perawatan Fasilitas**: Pembuatan tiket perbaikan (`MaintenanceTicket`), penugasan teknisi (`Technician`), dan notifikasi otomatis perubahan status (`OPEN -> IN_PROGRESS -> RESOLVED`) kepada penghuni dan pemilik kos.

---

## Konsep OOP & Design Pattern
- **Encapsulation**: Seluruh atribut `private` dengan validasi di konstruktor/setter dan `Collections.unmodifiableList(...)` untuk koleksi.
- **Abstract Class & Inheritance**:
  - `Room` $\rightarrow$ `StandardRoom`, `DeluxeRoom`, `VIPRoom`
  - `User` $\rightarrow$ `Tenant`, `Owner`, `Technician`
- **Interfaces**: `UtilityBillingStrategy`, `PaymentMethod`, `TicketObserver`.
- **Polymorphism (*Dynamic Dispatch*)**: Iterasi `List<Room>`, `List<User>`, pemanggilan *Strategy* utilitas & pembayaran, serta `List<TicketObserver>`.
- **Relationship**: *Composition* (`BoardingHouse` $\rightarrow$ `Room`, `MonthlyInvoice` $\rightarrow$ `InvoiceItem`), *Aggregation* (`LeaseContract` $\rightarrow$ `Tenant` & `Room`), *Association* (`MaintenanceTicket`), dan *Dependency* (`KostManagementService` $\rightarrow$ Strategy, `RoomFactory` $\rightarrow$ `Room`).
- **Design Pattern**:
  - **Strategy Pattern** (`UtilityBillingStrategy` & `PaymentMethod`)
  - **Observer Pattern** (`TicketObserver` pada `Tenant` & `Owner`)
  - **Factory Pattern** (`RoomFactory`)

---

## UML Class Diagram
![UML Class Diagram](docs/UML_Class_Diagram_Kost_Pintar.png)

---

## Struktur Package
```text
src/kostpintar/
├── model/      # Room, StandardRoom, DeluxeRoom, VIPRoom, User, Tenant, Owner, Technician,
│               # BoardingHouse, LeaseContract, MonthlyInvoice, InvoiceItem, MaintenanceTicket
├── pattern/    # UtilityBillingStrategy, FlatUtilityStrategy, MeteredUtilityStrategy,
│               # PaymentMethod, CashPayment, QrisPayment, BankTransferPayment,
│               # TicketObserver, RoomFactory
├── service/    # KostManagementService
└── main/       # Main (CLI Driver)
```

---

## Cara Menjalankan

Masuk ke direktori proyek `uas_pbo_kost_pintar`, lalu jalankan dengan salah satu cara berikut:

1. **Menggunakan skrip otomatis (Windows):**
   ```powershell
   .\run.bat
   ```
2. **Menggunakan arsip JAR:**
   ```powershell
   java -jar kost-pintar.jar
   ```
3. **Compile & run manual (PowerShell):**
   ```powershell
   javac -d out (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
   java -cp out kostpintar.main.Main
   ```
