package app;

public class CalcCostDelivery implements CostCalculator {

    private static final double DELIVERY_PRICE = 7.0;

    private final CalcCostBase calcCostBase = new CalcCostBase();

    @Override
    public double calcCost(Product product) {
        return calcCostBase.calcCost(product) + DELIVERY_PRICE;
    }
}
