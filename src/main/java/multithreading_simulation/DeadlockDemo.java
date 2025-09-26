package multithreading_simulation;

public class DeadlockDemo {
    private final Object bike = new Object();
    private final Object helmet = new Object();

    public void createDeadlock() {
        Thread t1 = new Thread(() -> {
            synchronized (bike) {
                System.out.println("Agent1 got Bike, waiting for Helmet...");
                synchronized (helmet) {
                    System.out.println("Agent1 got Helmet!");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (helmet) {
                System.out.println("Agent2 got Helmet, waiting for Bike...");
                synchronized (bike) {
                    System.out.println("Agent2 got Bike!");
                }
            }
        });

        t1.start();
        t2.start();
    }
}

