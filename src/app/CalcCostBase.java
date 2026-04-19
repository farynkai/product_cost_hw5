package app;

public class CalcCostBase implements CostCalculator {

    @Override
    public double calcCost(Product product) {
        return product.getQuota() * product.getPrice();
    }
}
