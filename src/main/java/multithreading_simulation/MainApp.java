package multithreading_simulation;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class MainApp {
    public static void main(String[] args) throws Exception {
        Queue<String> orderQueue = new LinkedList<>();
        Object lock = new Object();
        AtomicInteger deliveries = new AtomicInteger(0);

        // Restaurant thread
        Restaurant restaurant = new Restaurant(orderQueue, lock);
        restaurant.start();

        // Delivery Agents
        ExecutorService deliveryPool = Executors.newFixedThreadPool(5);
        for (int i = 1; i <= 5; i++) {
            deliveryPool.submit(new DeliveryAgent(orderQueue, lock, deliveries, i));
        }

        // Price Calculation
        ExecutorService priceService = Executors.newSingleThreadExecutor();
        Future<Double> priceFuture = priceService.submit(new PriceCalculator(500, 0.1));
        System.out.println("Discounted Price: " + priceFuture.get());
        priceService.shutdown();

        // Async tasks
        AsyncTasks.runAsyncTasks();

        // Analytics
        System.out.println("Total Revenue: " + Analytics.calculateRevenue());

        // Daemon thread
        AutoSaveDaemon autoSave = new AutoSaveDaemon();
        autoSave.start();

        // Status updates
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(() ->
                        System.out.println("Status: " + deliveries.get() + " orders delivered."),
                0, 5, TimeUnit.SECONDS);

        // Run for 20s
        Thread.sleep(20000);

        // Shutdown
        deliveryPool.shutdownNow();
        scheduler.shutdown();
        autoSave.stopDaemon();
        System.out.println("Simulation ended. Total Deliveries: " + deliveries.get());

        // Run demos
        new DeadlockDemo().createDeadlock();
        new LivelockDemo().createLivelock();
        new RaceConditionDemo().runDemo();
        new StarvationDemo().runDemo();
    }
}


