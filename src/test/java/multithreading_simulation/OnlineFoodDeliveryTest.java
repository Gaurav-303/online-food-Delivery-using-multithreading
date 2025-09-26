package multithreading_simulation;

import org.junit.jupiter.api.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

public class OnlineFoodDeliveryTest {

    private Queue<String> orderQueue;
    private Object lock;
    private AtomicInteger deliveries;

    @BeforeEach
    void setUp() {
        orderQueue = new LinkedList<>();
        lock = new Object();
        deliveries = new AtomicInteger(0);
    }

    @Test
    @DisplayName("Restaurant should prepare orders")
    void testRestaurantPreparesOrders() throws InterruptedException {
        Restaurant restaurant = new Restaurant(orderQueue, lock);
        restaurant.start();
        restaurant.join();

        assertFalse(orderQueue.isEmpty(), "Orders should be added to the queue by the restaurant.");
    }

    @Test
    @DisplayName("Delivery agent should deliver orders")
    void testDeliveryAgentDeliversOrders() throws InterruptedException {
        orderQueue.add("Order-1");
        DeliveryAgent agent = new DeliveryAgent(orderQueue, lock, deliveries, 1);
        Thread t = new Thread(agent);
        t.start();

        Thread.sleep(1000); // wait for delivery
        agent.stopAgent();
        t.interrupt();
        t.join();

        assertEquals(1, deliveries.get(), "One order should have been delivered.");
    }

    @Test
    @DisplayName("PriceCalculator should return discounted price")
    void testPriceCalculator() throws Exception {
        ExecutorService service = Executors.newSingleThreadExecutor();
        Future<Double> future = service.submit(new PriceCalculator(100, 0.2));

        assertEquals(80.0, future.get(), 0.01, "Price should be correctly discounted.");
        service.shutdown();
    }

    @Test
    @DisplayName("Analytics should calculate total revenue")
    void testAnalyticsRevenue() {
        double revenue = Analytics.calculateRevenue();
        assertEquals(1000.0, revenue, 0.01, "Revenue should match the sum of sample data.");
    }

    @Test
    @DisplayName("Async tasks should complete successfully")
    void testAsyncTasks() {
        assertDoesNotThrow(AsyncTasks::runAsyncTasks, "Async tasks should complete without error.");
    }

    @Test
    @DisplayName("Daemon thread should run in background")
    void testDaemonThread() throws InterruptedException {
        AutoSaveDaemon daemon = new AutoSaveDaemon();
        daemon.start();
        Thread.sleep(2000); // Let it run once
        daemon.stopDaemon();
        assertTrue(daemon.isDaemon(), "Thread should be a daemon.");
    }

    @Test
    @DisplayName("Race condition should produce inconsistent result")
    void testRaceCondition() throws InterruptedException {
        RaceConditionDemo demo = new RaceConditionDemo();
        demo.runDemo();
        // Because of race condition, result should be < 2000
        assertTrue(demo.getCount() < 2000, "Race condition should cause incorrect count.");
    }
}

