import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Optional;

public class OrderProcessingSystem {

    public static void main(String[] args) {
        OrderRepository repository = new OrderRepository();
        OrderService service = new OrderService(repository);
        OrderScheduler scheduler = new OrderScheduler(service);
        scheduler.start();
        Scanner sc = new Scanner(System.in);
        try {
            while (true) {
                System.out.println("_______ Order Processing System _______");
                System.out.println("1. Create Order");
                System.out.println("2. Search Order by ID");
                System.out.println("3. Cancel Order");
                System.out.println("4. View All Orders");
                System.out.println("5. Search Orders by Status");
                System.out.println("6. Exit");
                System.out.println("________________________________________");
                System.out.print("Enter Your Choice: ");
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();
                        List<OrderItem> items = createItems(sc);
                        String newOrderId = service.createOrder(name, items);
                        System.out.println("Order created with Id: " + newOrderId);
                        break;
                    case 2:
                        System.out.print("Enter Order Id: ");
                        String orderId = sc.nextLine();
                        Order fetchedOrder = service.getOrder(orderId);
                        if (fetchedOrder != null)
                            System.out.println(fetchedOrder);
                        else
                            System.out.println("Not Found");
                        break;
                    case 3:
                        System.out.print("Enter Order Id: ");
                        orderId = sc.nextLine();
                        System.out.println(service.cancelOrder(orderId));
                        break;
                    case 4:
                        List<Order> AllOrders = service.getAllOrders();
                        if(AllOrders.isEmpty()) {
                            System.out.println("No orders found");
                        }
                        for(Order order : AllOrders) {
                            System.out.println(order);
                        }
                        break;
                    case 5:
                        System.out.print("Enter Status: ");
                        String status = sc.nextLine();
                        Optional<OrderStatus> findStatus = OrderStatus.fromString(status.toUpperCase());
                        if (!findStatus.isPresent()) {
                            System.out.println("Invalid Status");
                            break;
                        }
                        List<Order> filteredOrders = service.getOrdersByStatus(findStatus.get());
                        if(filteredOrders.isEmpty()) {
                            System.out.println("No Orders Found");
                        }
                        for(Order order : filteredOrders) {
                            System.out.println(order);
                        }
                        break;
                    case 6:
                        System.out.println(" Exiting System.");
                        scheduler.stop();
                        return;
                    default:
                        System.out.println(" Invalid Option. Try Again.");
                }
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }

    public static List<OrderItem> createItems(Scanner sc) {
        List<OrderItem> items = new ArrayList<>();
        int input = 0;
        do {
            System.out.print("Enter Product: ");
            String product = sc.nextLine();
            System.out.print("Enter Quantity: ");
            int quantity = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Price: ");
            double price = Double.parseDouble(sc.nextLine());
            items.add(new OrderItem(product, quantity, price));
            System.out.println("Add more items (1-YES / 0-No)");
            input = Integer.parseInt(sc.nextLine());
        } while (input == 1);
        return items;
    }
}