package multithreading_simulation;

public class StarvationDemo {
    public void runDemo() {
        Runnable task = () -> {
            while (true) {
                System.out.println(Thread.currentThread().getName() + " running...");
            }
        };

        Thread high = new Thread(task, "HighPriority");
        Thread low = new Thread(task, "LowPriority");

        high.setPriority(Thread.MAX_PRIORITY);
        low.setPriority(Thread.MIN_PRIORITY);

        high.start();
        low.start();
    }
}

