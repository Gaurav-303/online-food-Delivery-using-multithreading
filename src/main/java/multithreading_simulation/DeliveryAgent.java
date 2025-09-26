package multithreading_simulation;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;

public class DeliveryAgent implements Runnable {
    private final Queue<String> orderQueue;
    private final Object lock;
    private final AtomicInteger successfulDeliveries;
    private final int id;
    private volatile boolean running = true;

    public DeliveryAgent(Queue<String> orderQueue, Object lock, AtomicInteger counter, int id) {
        this.orderQueue = orderQueue;
        this.lock = lock;
        this.successfulDeliveries = counter;
        this.id = id;
    }

    public void stopAgent() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            synchronized (lock) {
                while (orderQueue.isEmpty()) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        return;
                    }
                }
                String order = orderQueue.poll();
                System.out.println("Agent-" + id + " delivering " + order);
                successfulDeliveries.incrementAndGet();
            }
            try {
                Thread.sleep(700); // simulate delivery time
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}


