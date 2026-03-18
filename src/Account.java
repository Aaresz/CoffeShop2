public class Account {
    private double cost;
    private double revenue;

    public Account() {
        cost = 0.0;
        revenue = 0.0;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }

    public double getCost() {
        return cost;
    }

    public double getRevenue() {
        return revenue;
    }

    public double getProfit() {
        return revenue - cost;
    }
}