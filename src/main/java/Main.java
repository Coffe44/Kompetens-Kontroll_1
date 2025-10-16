import java.util.List;

public class Main
{
    static void main()
    {
        Manager manager = new Manager();
        OrderFactory orderFactory = new OrderFactory(manager);
        DataHandler dataHandler = new DataHandler();

        manager.addProduct(new Product(1, "RedBull", "EnergyDrink", 1));
        manager.addProduct(new Product(2, "Monster", "EnergyDrink", 2));
        manager.addProduct(new Product(3, "Bread", "Bakery", 3));
        manager.addProduct(new Product(4, "Cookie", "Bakery", 4));
        manager.addProduct(new Product(5, "Milk", "Dairy", 5));
        manager.addProduct(new Product(6, "Cheese", "Dairy", 6));

        try
        {
            orderFactory.createOrder(1, List.of(
                    manager.findByName("RedBull"),
                    manager.findByName("Cheese")), "Harry");

            orderFactory.createOrder(2, List.of(
                    manager.findByName("RedBull"),
                    manager.findByName("Cheese")), "Harriette");

            orderFactory.createOrder(3, List.of(
                    manager.findByName("RedBull"),
                    manager.findByName("Cookie")), "Harry");
        }
        catch (ProductNotFound | EmptyOrder e)
        {
            System.err.println("Error: " + e.getMessage());
        }

        System.out.println("\n=== EnergyDrinks Sorted by Price ===");
        dataHandler.findByCategory(manager.getAllProducts(), "EnergyDrink")
                .forEach(System.out::println);

        System.out.println("\n=== Harry's Total Order Value ===");
        double total = dataHandler.calculateTotalOrderValue(
                manager.getCustomerOrderHistory().get("Harry"));
        System.out.println("Total: " + total + "kr");

        System.out.println("\n=== Top 3 Most Purchased Products ===");
        dataHandler.Top3(manager.getAllOrders()).forEach(System.out::println);
    }
}
