public class Main {
    public static void main(String[] args) throws InterruptedException {
        ShoeWarehouse warehouse = new ShoeWarehouse(3);
        int totalOrders = 5;

        Thread producer = new Thread(() -> {
            for (int i = 1; i <= totalOrders; i++) {
                String shoeType = ShoeWarehouse.productTypes.get((i - 1) % ShoeWarehouse.productTypes.size());
                int quantity = i * 2;
                Order order = new Order(i, shoeType, quantity);
                warehouse.receiveOrder(order);
            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            for (int i = 0; i < totalOrders; i++) {
                warehouse.fulfillOrder();
            }
        }, "Consumer");

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();
    }
}