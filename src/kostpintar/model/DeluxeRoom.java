package kostpintar.model;

/**
 * Subclass kamar tipe Deluxe dengan AC dan kamar mandi dalam.
 */
public class DeluxeRoom extends Room {
    private double acMaintenanceFee;

    public DeluxeRoom(String roomNumber, int floor, double baseMonthlyPrice, double acMaintenanceFee) {
        super(roomNumber, floor, baseMonthlyPrice);
        if (acMaintenanceFee < 0) {
            throw new IllegalArgumentException("Biaya perawatan AC tidak boleh negatif.");
        }
        this.acMaintenanceFee = acMaintenanceFee;
    }

    public double getAcMaintenanceFee() {
        return acMaintenanceFee;
    }

    public void setAcMaintenanceFee(double acMaintenanceFee) {
        if (acMaintenanceFee < 0) {
            throw new IllegalArgumentException("Biaya perawatan AC tidak boleh negatif.");
        }
        this.acMaintenanceFee = acMaintenanceFee;
    }

    @Override
    public double calculateMonthlyRent() {
        return getBaseMonthlyPrice() + acMaintenanceFee;
    }

    @Override
    public String getRoomType() {
        return "Deluxe";
    }

    @Override
    public String getIncludedFacilities() {
        return "Kasur Queen, Lemari, AC, KM Dalam, Wi-Fi";
    }
}
