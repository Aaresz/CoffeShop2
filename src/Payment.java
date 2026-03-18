public class Payment {
    private double amountPaid;
    private double change;

    public Payment(double amountPaid){
        this.amountPaid = amountPaid;
        this.change = 0.0;
    }

    public void calculateChange(double totalPrice){
        change = amountPaid - totalPrice;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public double getChange() {
        return change;
    }
}