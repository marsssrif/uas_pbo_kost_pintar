package kostpintar.pattern;

/**
 * Strategi tarif utilitas berbasis pemakaian meteran listrik (kWh) dan air (m3).
 */
public class MeteredUtilityStrategy implements UtilityBillingStrategy {
    private final double ratePerKwh;
    private final double ratePerCubicMeter;

    public MeteredUtilityStrategy(double ratePerKwh, double ratePerCubicMeter) {
        if (ratePerKwh < 0 || ratePerCubicMeter < 0) {
            throw new IllegalArgumentException("Tarif per satuan tidak boleh negatif.");
        }
        this.ratePerKwh = ratePerKwh;
        this.ratePerCubicMeter = ratePerCubicMeter;
    }

    @Override
    public double calculateUtilityCost(int electricityKwh, int waterCubicMeters) {
        if (electricityKwh < 0 || waterCubicMeters < 0) {
            throw new IllegalArgumentException("Pemakaian listrik dan air tidak boleh negatif.");
        }
        return (electricityKwh * ratePerKwh) + (waterCubicMeters * ratePerCubicMeter);
    }

    @Override
    public String getStrategyName() {
        return String.format("Tarif Meteran (Rp %,.0f/kWh & Rp %,.0f/m3)", ratePerKwh, ratePerCubicMeter);
    }
}
