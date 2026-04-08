package tr.edu.mu.se3006.presentation;
import tr.edu.mu.se3006.business.OrderService;
import tr.edu.mu.se3006.domain.Order;
public class OrderController {
    // TODO: Define OrderService dependency and use Constructor Injection
    private OrderService orderService;
    
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    public void handleUserRequest(Long productId, int quantity) {
        System.out.println(">>> New Request: Product ID=" + productId + ", Quantity=" + quantity);
        Order order;
        // TODO: Call placeOrder inside a try-catch block.
        try {
            order = orderService.placeOrder(productId, quantity);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ ERROR: " + e.getMessage());
            return;
        }
        
        // Print "✅ Order Confirmed" on success, or "❌ ERROR: [message]" on failure.
        System.out.println("✅ Order Confirmed. Order ID: " + order.getId() + ", Product ID: " + order.getProductId());

    }
}
