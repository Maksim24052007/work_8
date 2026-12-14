import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ShoeWarehouse {
    public static final List<String> productTypes = List.of(
            "Nike", "Adidas", "Puma", "Reebok", "New Balance"
    );

    private final List<Order> orders = new ArrayList<>();
    private final int capacity;
    private final ExecutorService fulfillmentExecutor;

    public ShoeWarehouse(int capacity, int fulfillmentThreads) {
        this.capacity = capacity;
        this.fulfillmentExecutor = Executors.newFixedThreadPool(fulfillmentThreads);
    }

    public void receiveOrder(Order order) {
        synchronized (this) {
            while (orders.size() >= capacity) {
                try {
                    System.out.println("[" + Thread.currentThread().getName() + "] Склад полон (" + orders.size() + "/" + capacity + "), ждём...");
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            orders.add(order);
            System.out.println("[" + Thread.currentThread().getName() + "] Принят заказ: " + order + " (на складе: " + orders.size() + ")");
            notifyAll();
        }
    }

    public Order fulfillOrder() {
        synchronized (this) {
            while (orders.isEmpty()) {
                try {
                    System.out.println("[" + Thread.currentThread().getName() + "] Склад пуст, ждём заказы...");
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return null;
                }
            }

            Order order = orders.remove(0);
            System.out.println("[" + Thread.currentThread().getName() + "] Обработан заказ: " + order + " (осталось: " + orders.size() + ")");
            notifyAll();
            return order;
        }
    }

    public void processOrderAsync() {
        fulfillmentExecutor.submit(this::fulfillOrder);
    }

    public void shutdownAndAwaitFulfillment() throws InterruptedException {
        fulfillmentExecutor.shutdown();
        if (!fulfillmentExecutor.awaitTermination(10, TimeUnit.SECONDS)) {
            fulfillmentExecutor.shutdownNow();
        }
    }
}