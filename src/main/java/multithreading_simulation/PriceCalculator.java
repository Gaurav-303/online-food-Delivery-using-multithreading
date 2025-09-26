package multithreading_simulation;

import java.util.concurrent.Callable;

public class PriceCalculator implements Callable<Double> {
    private final double price;
    private final double discount;

    public PriceCalculator(double price, double discount) {
        this.price = price;
        this.discount = discount;
    }

    @Override
    public Double call() {
        return price - (price * discount);
    }
}

