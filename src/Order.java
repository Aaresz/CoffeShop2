import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<OrderItem> items;
    private double totalPrice;
    private Member member;

    public Order(List<OrderItem> items){
        this.items = items;
        this.totalPrice = 0.0;
    }

    public void addItem(Product product, int quantity, String temperature, String sweetness){
        OrderItem item = new OrderItem(product, quantity, temperature, sweetness);
        items.add(item);
    }

    public void removeItem(int index){
        if(index >= 0 && index < items.size()){
            items.remove(index);
        }
    }

    public void clearItems() {
        items.clear();
    }

    public double calculateTotal(){
        totalPrice = 0.0;
        for (OrderItem item : items) {
            totalPrice += item.getSubTotal();
        }
        return totalPrice;
    }

    public double getTotal() {
        return totalPrice;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setMember(Member member){
        this.member = member;
    }

    public Member getMember() {
        return member;
    }
}