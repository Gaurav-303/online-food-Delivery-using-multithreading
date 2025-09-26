package multithreading_simulation;

public class RaceConditionDemo {
    private int count = 0;

    public void runDemo() {
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                count++; // race condition (no sync)
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException ignored) {}
        System.out.println("Final count (Race Condition): " + count);
    }


    public int getCount() {
        return count;
    }
}


