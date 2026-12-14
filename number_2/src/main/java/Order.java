public record Order(int id_order, String type_shoe, int quantity){
    @Override
    public int id_order() {
        return id_order;
    }

    @Override
    public String type_shoe() {
        return type_shoe;
    }

    @Override
    public int quantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id_order=" + id_order +
                ", type_shoe='" + type_shoe + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}