import java.util.List;
import java.util.ArrayList;

public class ShoeWarehouse {
    public static final List<String> productTypes = List.of("Nike", "Adidas", "Puma", "Reebok", "New Balance");
    private final List<Order> orders = new ArrayList<>();
    private final int capacity;
    public ShoeWarehouse (int capacity) {
        this.capacity = capacity;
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
}
