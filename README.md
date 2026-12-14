<div align="center">

<img src="docs/banner.svg" alt="Kost Pintar Animated Banner" width="100%" />

<br/><br/>

![Java](https://img.shields.io/badge/Java-21%20LTS-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Paradigm-OOP%20%26%20Dynamic%20Dispatch-1F3864?style=for-the-badge)
![Design Patterns](https://img.shields.io/badge/Design%20Patterns-Strategy%20%7C%20Observer%20%7C%20Factory-2E5090?style=for-the-badge)
![PENS](https://img.shields.io/badge/PENS-D4%20Teknik%20Informatika-0F766E?style=for-the-badge)
[![YouTube Demo](https://img.shields.io/badge/YouTube-Video%20Demo-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://youtu.be/sg1s9BzORPo)

**Aplikasi CLI Java untuk Proyek UAS Praktikum Pemrograman Berbasis Objek**  
*Marsha Rifky Febriansyah (`3125600031`) • 2 D4 Teknik Informatika B • Politeknik Elektronika Negeri Surabaya (PENS)*

</div>

<img src="docs/divider.svg" width="100%" />

## Video Demo (YouTube)

<div align="center">
  <a href="https://youtu.be/sg1s9BzORPo" target="_blank">
    <img src="docs/youtube_demo.svg" alt="Tonton Video Demo Kost Pintar di YouTube" width="540" />
  </a>
  <br/>
  <sub>Klik logo di atas atau buka langsung: <a href="https://youtu.be/sg1s9BzORPo">https://youtu.be/sg1s9BzORPo</a></sub>
</div>

<img src="docs/divider.svg" width="100%" />

## Live CLI Demo

<div align="center">
  <img src="docs/demo_cli.gif" alt="Demo Animasi CLI Kost Pintar" width="100%" />
</div>

<img src="docs/divider.svg" width="100%" />

## 3 Alur Bisnis Utama

| No | Alur Bisnis | Mekanisme & Class Terlibat |
| :-: | :--- | :--- |
| **1** | **Operasional Kamar & Kontrak Sewa** (*Check-in / Check-out*) | Pengelolaan kamar (`StandardRoom`, `DeluxeRoom`, `VIPRoom`), pembuatan `LeaseContract`, dan sinkronisasi status `occupied` agar bebas *double-booking*. |
| **2** | **Utilitas, Tagihan Bulanan & Pembayaran** | Pembuatan `MonthlyInvoice` + `InvoiceItem` dengan pilihan tarif listrik/air (*Flat* vs *Meteran* kWh/m3) serta pelunasan via **Tunai**, **QRIS**, atau **Transfer Bank**. |
| **3** | **Komplain & Perawatan Fasilitas** | Pembuatan `MaintenanceTicket`, penugasan `Technician`, dan notifikasi otomatis perubahan status (`OPEN -> IN_PROGRESS -> RESOLVED`) ke penghuni & pemilik kos. |

<img src="docs/divider.svg" width="100%" />

## Konsep OOP & Design Pattern

- **Encapsulation**: Seluruh atribut `private` dengan validasi di konstruktor/setter serta `Collections.unmodifiableList(...)` untuk koleksi.
- **Abstract Class & Inheritance**:
  - `Room` (`<<abstract>>`) $\rightarrow$ `StandardRoom`, `DeluxeRoom`, `VIPRoom`
  - `User` (`<<abstract>>`) $\rightarrow$ `Tenant`, `Owner`, `Technician`
- **Interfaces**: `UtilityBillingStrategy`, `PaymentMethod`, dan `TicketObserver`.
- **Polymorphism (*Dynamic Dispatch*)**: Dibuktikan pada iterasi `List<Room>` (`calculateMonthlyRent()`), `List<User>` (`getProfileSummary()`), pemanggilan *Strategy*, dan *Observer*.
- **Relationship**: *Composition* (`BoardingHouse` $\rightarrow$ `Room`, `MonthlyInvoice` $\rightarrow$ `InvoiceItem`), *Aggregation* (`LeaseContract` $\rightarrow$ `Tenant` & `Room`), *Association* (`MaintenanceTicket`), dan *Dependency* (`KostManagementService`, `RoomFactory`).
- **3 Design Patterns**:
  - **Strategy Pattern** — `UtilityBillingStrategy` (`FlatUtilityStrategy`, `MeteredUtilityStrategy`) & `PaymentMethod` (`CashPayment`, `QrisPayment`, `BankTransferPayment`).
  - **Observer Pattern** — `TicketObserver` diimplementasikan oleh `Tenant` & `Owner` untuk menerima pembaruan status tiket secara otomatis.
  - **Factory Pattern** — `RoomFactory` untuk instansiasi terpusat varian kamar.

<img src="docs/divider.svg" width="100%" />

## UML Class Diagram

<div align="center">
  <img src="docs/UML_Class_Diagram_Kost_Pintar.png" alt="UML Class Diagram Kost Pintar" width="95%" />
</div>

<img src="docs/divider.svg" width="100%" />

## Struktur Proyek (24 File Java)

<details>
<summary><b>Klik untuk melihat struktur lengkap package & class</b></summary>

```text
uas_pbo_kost_pintar/
├── docs/
│   ├── banner.svg
│   ├── divider.svg
│   ├── youtube_demo.svg
│   ├── demo_cli.gif
│   ├── UML_Class_Diagram_Kost_Pintar.png
│   └── uml_class_diagram.puml
├── src/kostpintar/
│   ├── model/      # Room, StandardRoom, DeluxeRoom, VIPRoom, User, Tenant, Owner, Technician,
│   │               # BoardingHouse, LeaseContract, MonthlyInvoice, InvoiceItem, MaintenanceTicket
│   ├── pattern/    # UtilityBillingStrategy, FlatUtilityStrategy, MeteredUtilityStrategy,
│   │               # PaymentMethod, CashPayment, QrisPayment, BankTransferPayment,
│   │               # TicketObserver, RoomFactory
│   ├── service/    # KostManagementService
│   └── main/       # Main (CLI Driver)
├── kost-pintar.jar
└── run.bat
```

</details>

<img src="docs/divider.svg" width="100%" />

## Cara Menjalankan

Masuk ke direktori proyek `uas_pbo_kost_pintar`, lalu pilih salah satu cara berikut:

1. **Skrip otomatis (Windows):**
   ```powershell
   .\run.bat
   ```
2. **Arsip Runnable JAR:**
   ```powershell
   java -jar kost-pintar.jar
   ```
3. **Compile & Run manual (PowerShell):**
   ```powershell
   javac -d out (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
   java -cp out kostpintar.main.Main
   ```
