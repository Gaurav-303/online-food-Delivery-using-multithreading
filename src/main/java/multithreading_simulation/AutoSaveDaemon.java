package multithreading_simulation;

public class AutoSaveDaemon extends Thread {
    private volatile boolean running = true;

    public AutoSaveDaemon() {
        setDaemon(true);
    }

    public void stopDaemon() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(10000);
                System.out.println("[AutoSave] System state saved.");
            } catch (InterruptedException ignored) {}
        }
    }
}

