package multithreading_simulation;

public class LivelockDemo {
    public void createLivelock() {
        Thread t1 = new Thread(() -> {
            while (true) {
                System.out.println("Agent1 defers to Agent2...");
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            }
        });

        Thread t2 = new Thread(() -> {
            while (true) {
                System.out.println("Agent2 defers to Agent1...");
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            }
        });

        t1.start();
        t2.start();
    }
}

