package kostpintar.pattern;

/**
 * Strategy interface untuk perhitungan biaya utilitas (listrik & air) bulanan.
 */
public interface UtilityBillingStrategy {
    double calculateUtilityCost(int electricityKwh, int waterCubicMeters);

    String getStrategyName();
}
