package multithreading_simulation;

import java.util.Queue;

public class Restaurant extends Thread {
    private final Queue<String> orderQueue;
    private final Object lock;

    public Restaurant(Queue<String> orderQueue, Object lock) {
        this.orderQueue = orderQueue;
        this.lock = lock;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                Thread.sleep(500); // simulate cooking
                synchronized (lock) {
                    orderQueue.add("Order-" + i);
                    System.out.println("Restaurant prepared: Order-" + i);
                    lock.notifyAll();
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Restaurant interrupted!");
        }
    }
}

