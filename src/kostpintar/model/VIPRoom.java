package kostpintar.model;

/**
 * Subclass kamar tipe VIP dengan fasilitas lengkap termasuk water heater dan balkon.
 */
public class VIPRoom extends Room {
    private boolean hasBalcony;
    private double premiumServiceFee;

    public VIPRoom(String roomNumber, int floor, double baseMonthlyPrice, boolean hasBalcony, double premiumServiceFee) {
        super(roomNumber, floor, baseMonthlyPrice);
        if (premiumServiceFee < 0) {
            throw new IllegalArgumentException("Biaya layanan premium tidak boleh negatif.");
        }
        this.hasBalcony = hasBalcony;
        this.premiumServiceFee = premiumServiceFee;
    }

    public boolean isHasBalcony() {
        return hasBalcony;
    }

    public void setHasBalcony(boolean hasBalcony) {
        this.hasBalcony = hasBalcony;
    }

    public double getPremiumServiceFee() {
        return premiumServiceFee;
    }

    public void setPremiumServiceFee(double premiumServiceFee) {
        if (premiumServiceFee < 0) {
            throw new IllegalArgumentException("Biaya layanan premium tidak boleh negatif.");
        }
        this.premiumServiceFee = premiumServiceFee;
    }

    @Override
    public double calculateMonthlyRent() {
        return getBaseMonthlyPrice() + premiumServiceFee + (hasBalcony ? 100000 : 0);
    }

    @Override
    public String getRoomType() {
        return "VIP";
    }

    @Override
    public String getIncludedFacilities() {
        return "AC, KM Dalam + Water Heater, Kulkas Mini, Wi-Fi Prioritas" + (hasBalcony ? ", Balkon" : "");
    }
}
