import java.util.List;

public class OrderProcessingSystem {

    public static void main(String[] args)
            throws Exception {

        OrderRepository repository = new OrderRepository();

        OrderService service = new OrderService(repository);

        OrderScheduler scheduler = new OrderScheduler(service);

        scheduler.start();

        String order1 = service.createOrder("John", List.of(new OrderItem("Book", 1, 800)));

        String order2 = service.createOrder("Jane", List.of(new OrderItem("Phone", 1, 30000)));

        System.out.println("Created Orders");

        System.out.println(service.getOrder(order1));

        System.out.println(service.getOrder(order2));

        System.out.println(service.cancelOrder(order2));

        Thread.sleep(7000);

        System.out.println("All Orders After Scheduler");

        for(Order order : service.getAllOrders()) {
            System.out.println(order);
        }
        
        scheduler.stop();
    }
}