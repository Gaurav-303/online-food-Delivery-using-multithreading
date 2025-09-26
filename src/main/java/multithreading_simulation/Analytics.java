package multithreading_simulation;

import java.util.Arrays;
import java.util.List;

public class Analytics {
    public static double calculateRevenue() {
        List<Double> revenues = Arrays.asList(100.0, 200.0, 300.0, 400.0);
        return revenues.parallelStream().mapToDouble(Double::doubleValue).sum();
    }
}
