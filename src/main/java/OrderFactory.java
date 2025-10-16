import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class OrderFactory
{
    private static final Logger logger = LoggerFactory.getLogger(OrderFactory.class);
    private final Manager manager;

    public OrderFactory(Manager manager)
    {
        this.manager = manager;
    }

    public void createOrder(int id, List<Product> products, String customerName) throws EmptyOrder
    {
        if (products == null || products.isEmpty())
        {
            logger.error("Atempted to create empty order for customer {}", customerName);
            throw new EmptyOrder("Order cannot be empty");
        }

        Order order = new Order(id, products, customerName);
        manager.addOrder(order);
        logger.info("Added new order for {}", customerName);
    }
}
