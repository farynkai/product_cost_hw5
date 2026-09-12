package app;

public class Main {

    public static void main(String[] args) {
        String[] data = getData();

        Product product = new Product(
                data[0],
                Integer.parseInt(data[1]),
                Double.parseDouble(data[2])
        );

        CostCalculator costBase = new CalcCostBase();
        double baseCost = costBase.calcCost(product);

        CostCalculator costDelivery = new CalcCostDelivery();
        double deliveryCost = costDelivery.calcCost(product);

        String baseOutput = String.format(
                "%s%nCost is %s %.2f.",
                product, Constants.CURRENCY, baseCost
        );

        String deliveryOutput = String.format(
                "%s%nCost is %s %.2f.",
                product, Constants.CURRENCY, deliveryCost
        );

        System.out.println(baseOutput);
        System.out.println(deliveryOutput);
    }

    public static String[] getData() {
        return new String[]{"abc", "5", "2.5"};
    }
}