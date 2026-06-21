import java.util.List;
import java.util.concurrent.*;

public class OrderScheduler {

    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    private final OrderService service;

    public OrderScheduler(OrderService service) {
        this.service = service;
    }

    //For testing purpose, I've kept schedular to execute after every 5 seconds.
    public void start() {
        scheduler.scheduleAtFixedRate(
                () -> {
                    List<Order> pendingOrders = service.getOrdersByStatus(OrderStatus.PENDING);
                    for(Order order : pendingOrders) {
                        synchronized (order) {
                            if(order.getStatus() == OrderStatus.PENDING) {
                                order.updateStatus(OrderStatus.PROCESSING);
                                System.out.println("Scheduler moved order " + order.getOrderId() + " to PROCESSING");
                            }
                        }
                    }
                },
                5,
                5,
                TimeUnit.SECONDS
        );
    }

    public void stop() {
        scheduler.shutdown();
    }
}