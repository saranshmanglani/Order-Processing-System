import java.util.List;
import java.util.UUID;

public class Order {

    private final String orderId;
    private final String customer;
    private final List<OrderItem> items;

    private volatile OrderStatus status;

    public Order(String customer, List<OrderItem> items) {
        this.orderId = UUID.randomUUID().toString();
        this.customer = customer;
        this.items = items;
        this.status = OrderStatus.PENDING;
    }

    public synchronized void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
    }

    public synchronized OrderStatus getStatus() {
        return status;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    @Override
    public String toString() {
        return "Order{\n" +
                "\tOrderId = " + orderId + ",\n" +
                "\tCustomer = " + customer + ",\n" +
                "\tStatus = " + status.name() + ",\n" +
                "\tItems = " + items +
                "\n}";
    }
}