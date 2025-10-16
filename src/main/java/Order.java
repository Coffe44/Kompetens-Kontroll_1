import java.util.List;

public class Order
{
    private final int orderId;
    private final List<Product> products;
    private final String customerName;

    public Order(int orderId, List<Product> products, String customerName)
    {
        this.orderId = orderId;
        this.products = products;
        this.customerName = customerName;
    }

    //<editor-fold desc="getter">
    public int getOrderId() {
        return orderId;
    }

    public List<Product> getProducts() {
        return products;
    }

    public String getCustomerName() {
        return customerName;
    }
    //</editor-fold>

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", products=" + products +
                ", customerName='" + customerName + '\'' +
                '}';
    }
}