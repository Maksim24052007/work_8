class EvenThread extends Thread {
    public EvenThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i += 2) {
            System.out.println("[" + getName() + "] Чётно: " + i);
        }
    }
}

public class TwoThreads {
    public static void main(String[] args) throws InterruptedException {
        Thread evenThread = new EvenThread("even-Thread");

        Runnable oddTask = () -> {
            String name = Thread.currentThread().getName();
            for (int i = 1; i < 10; i += 2) {
                System.out.println("[" + name + "] Нечётно: " + i);
            }
        };
        Thread oddThread = new Thread(oddTask, "odd-Thread");

        evenThread.start();
        oddThread.start();

        evenThread.join();
        oddThread.join();
    }
}