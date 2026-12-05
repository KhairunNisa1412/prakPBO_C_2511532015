package shop.shipping;

public class SameDayRate implements ShippingRate {
    private static final long BASE_COST = 25_000L;
    private static final long EXTRA_PER_KG = 10_000L;

    @Override
    public long costFor(int grams) {
        if (grams <= 0) {
            return 0L;
        }
        long kg = (grams + 999) / 1000L;
        if (kg <= 3) {
            return BASE_COST;
        }
        return BASE_COST + (kg - 3) * EXTRA_PER_KG;
    }
}