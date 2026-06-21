public class OrderItem {

    private final String product;
    private final int quantity;
    private final double price;

    public OrderItem(String product, int quantity, double price) {
        this.product = product;
        this.quantity = quantity;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product = " + product + " Quantity = " + quantity + " Price = " + price;
    }
}