package kostpintar.pattern;

/**
 * Strategi tarif utilitas flat per bulan (tanpa menghitung meteran).
 */
public class FlatUtilityStrategy implements UtilityBillingStrategy {
    private final double fixedMonthlyFee;

    public FlatUtilityStrategy(double fixedMonthlyFee) {
        if (fixedMonthlyFee < 0) {
            throw new IllegalArgumentException("Tarif flat tidak boleh negatif.");
        }
        this.fixedMonthlyFee = fixedMonthlyFee;
    }

    @Override
    public double calculateUtilityCost(int electricityKwh, int waterCubicMeters) {
        return fixedMonthlyFee;
    }

    @Override
    public String getStrategyName() {
        return String.format("Tarif Flat (Rp %,.0f/bln)", fixedMonthlyFee);
    }
}
