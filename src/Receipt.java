public class Receipt {
    private Order order;
    private Payment payment;

    public Receipt(Order order, Payment payment){
        this.payment = payment;
        this.order = order;
    }

    public String printReceipt(){
        StringBuilder text = new StringBuilder();

        text.append("===== RECEIPT =====\n");

        for(OrderItem item : order.getItems()){
            text.append(item.getProduct().getName())
                    .append(" [")
                    .append(item.getTemperature())
                    .append(", ")
                    .append(item.getSweetness())
                    .append("] x ")
                    .append(item.getQuantity())
                    .append(" = ")
                    .append(item.getSubTotal())
                    .append("\n");
        }

        text.append("------------------\n");
        text.append("Total: ").append(order.calculateTotal()).append("\n");
        text.append("Paid: ").append(payment.getAmountPaid()).append("\n");
        text.append("Change: ").append(payment.getChange()).append("\n");

        return text.toString();
    }
}