import org.slf4j.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Manager
{
    private static final Logger logger = LoggerFactory.getLogger(Manager.class);

    private final List<Product> allProducts = new ArrayList<>();
    private final List<Order> allOrders = new ArrayList<>();
    private final Map<String, List<Order>> customerOrderHistory = new HashMap<>();

    public void addProduct(Product product)
    {
        allProducts.add(product);
        logger.info("Added product: {}", product);
    }

    public void addOrder(Order order)
    {
        allOrders.add(order);
        customerOrderHistory
                .computeIfAbsent(order.getCustomerName(), k -> new ArrayList<>())
                        .add(order);
        logger.info("Added order: {}", order);
    }

    public Product findByName(String name) throws ProductNotFound
    {
        return getAllProducts().stream()
                .filter(product -> product.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() ->
                {
                    logger.warn("Product not found: {}", name);
                    return new ProductNotFound("Product not found" + name);
                });
    }

    //<editor-fold desc="getter">
    public List<Product> getAllProducts() {
        return allProducts;
    }

    public List<Order> getAllOrders() {
        return allOrders;
    }

    public Map<String, List<Order>> getCustomerOrderHistory() {
        return customerOrderHistory;
    }
    //</editor-fold>

}
