public class OrderItem {
    private Product product;
    private int quantity;
    private String temperature;
    private String sweetness;

    public OrderItem(Product product, int quantity, String temperature, String sweetness){
        this.product = product;
        this.quantity = quantity;
        this.temperature = temperature;
        this.sweetness = sweetness;
    }

    public double getSubTotal(){
        return product.getPrice() * quantity;
    }

    public Product getProduct(){
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getTemperature() {
        return temperature;
    }

    public String getSweetness() {
        return sweetness;
    }
}