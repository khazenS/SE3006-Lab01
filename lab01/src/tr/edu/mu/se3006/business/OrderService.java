package tr.edu.mu.se3006.business;
import tr.edu.mu.se3006.persistence.ProductRepository;
import tr.edu.mu.se3006.domain.Order;

public class OrderService {
    // TODO: Define ProductRepository dependency
    private ProductRepository productRepository;
    // TODO: Implement Constructor Injection
    public OrderService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public Order placeOrder(Long productId, int quantity) {
        Order order = new Order(productId, quantity);
        // TODO 1: Find product via repository
        var product = productRepository.findById(order.getProductId());
        // TODO 2: Check stock (throw IllegalArgumentException if insufficient)
        if (product.getStock() < order.getQuantity()) {
            throw new IllegalArgumentException("Insufficient stock for product: " + product.getName());
        }
        // TODO 3: Reduce stock
        product.setStock(product.getStock() - order.getQuantity());
        // TODO 4: Save updated product
        productRepository.save(product);

        return order;
    }
}
