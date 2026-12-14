import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int capacity = 3;
        int totalOrders = 5;
        int fulfillmentThreads = 2;

        ShoeWarehouse warehouse = new ShoeWarehouse(capacity, fulfillmentThreads);
        ExecutorService orderSenderExecutor = Executors.newSingleThreadExecutor();

        for (int i = 1; i <= totalOrders; i++) {
            int orderId = i;
            String shoeType = ShoeWarehouse.productTypes.get((i - 1) % ShoeWarehouse.productTypes.size());
            int quantity = i * 2;

            orderSenderExecutor.submit(() -> {
                Order order = new Order(orderId, shoeType, quantity);
                warehouse.receiveOrder(order);
            });
        }

        for (int i = 0; i < totalOrders; i++) {
            warehouse.processOrderAsync();
        }

        orderSenderExecutor.shutdown();
        if (!orderSenderExecutor.awaitTermination(10, TimeUnit.SECONDS)) {
            orderSenderExecutor.shutdownNow();
        }

        warehouse.shutdownAndAwaitFulfillment();

        System.out.println("Все " + totalOrders + " заказов обработаны, оба пула корректно завершены.");
    }
}