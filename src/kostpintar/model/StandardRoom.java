package kostpintar.model;

/**
 * Subclass kamar tipe Standar dengan fasilitas dasar dan kamar mandi luar.
 */
public class StandardRoom extends Room {
    private boolean includeFan;

    public StandardRoom(String roomNumber, int floor, double baseMonthlyPrice, boolean includeFan) {
        super(roomNumber, floor, baseMonthlyPrice);
        this.includeFan = includeFan;
    }

    public boolean isIncludeFan() {
        return includeFan;
    }

    public void setIncludeFan(boolean includeFan) {
        this.includeFan = includeFan;
    }

    @Override
    public double calculateMonthlyRent() {
        return getBaseMonthlyPrice() + (includeFan ? 25000 : 0);
    }

    @Override
    public String getRoomType() {
        return "Standard";
    }

    @Override
    public String getIncludedFacilities() {
        return "Kasur, Lemari, KM Luar" + (includeFan ? ", Kipas Angin" : "");
    }
}
