import java.util.List;

public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public String createOrder(String customer, List<OrderItem> items) {
        Order order = new Order(customer, items);
        repository.save(order);
        return order.getOrderId();
    }

    public Order getOrder(String id) {
        return repository.findById(id).orElse(null);
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public List<Order> getOrdersByStatus(OrderStatus status) {
        return repository.findByStatus(status);
    }

    public String cancelOrder(String orderId) {
        Order order = getOrder(orderId);
        if (order == null) {
            return "No order found";
        }
        synchronized (order) {
            if(order.getStatus() != OrderStatus.PENDING) {
                return "Cannot cancel order " + orderId;
            }
            order.updateStatus(OrderStatus.CANCELLED);
            return "Order " + orderId + " Cancelled";
        }
    }
}