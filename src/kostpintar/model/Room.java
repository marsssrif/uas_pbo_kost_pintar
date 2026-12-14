package kostpintar.model;

/**
 * Abstract class merepresentasikan kamar kos secara umum.
 * Menerapkan encapsulation dan menjadi dasar hierarki inheritance kamar.
 */
public abstract class Room {
    private final String roomNumber;
    private final int floor;
    private double baseMonthlyPrice;
    private boolean occupied;

    public Room(String roomNumber, int floor, double baseMonthlyPrice) {
        if (roomNumber == null || roomNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Nomor kamar tidak boleh kosong.");
        }
        if (floor <= 0) {
            throw new IllegalArgumentException("Lantai harus lebih dari 0.");
        }
        setBaseMonthlyPrice(baseMonthlyPrice);
        this.roomNumber = roomNumber.trim();
        this.floor = floor;
        this.occupied = false;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public int getFloor() {
        return floor;
    }

    public double getBaseMonthlyPrice() {
        return baseMonthlyPrice;
    }

    public void setBaseMonthlyPrice(double baseMonthlyPrice) {
        if (baseMonthlyPrice <= 0) {
            throw new IllegalArgumentException("Harga sewa dasar harus lebih dari 0.");
        }
        this.baseMonthlyPrice = baseMonthlyPrice;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public abstract double calculateMonthlyRent();

    public abstract String getRoomType();

    public abstract String getIncludedFacilities();

    public String getSummary() {
        String status = occupied ? "Terisi" : "Tersedia";
        return String.format("[%s] Kamar %-4s (Lt.%d) | %-10s | Rp %,10.0f/bln | Fasilitas: %s",
                status, roomNumber, floor, getRoomType(), calculateMonthlyRent(), getIncludedFacilities());
    }
}
