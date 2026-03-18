import java.util.ArrayList;
import java.util.List;

public class SalesReport {
    private List<Order> orders;

    public SalesReport() {
        orders = new ArrayList<>();
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public int getTotalOrders() {
        return orders.size();
    }

    public double getTotalRevenue() {
        double total = 0.0;
        for (Order order : orders) {
            total += order.getTotal();
        }
        return total;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public String getSummaryText() {
        return "Total Orders: " + getTotalOrders() + "\n" +
                "Total Revenue: " + getTotalRevenue();
    }
}