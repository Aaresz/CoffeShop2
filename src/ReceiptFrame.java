import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ReceiptFrame extends JFrame {

    private JPanel ReceiptPage;
    private JLabel Total;
    private JLabel Payment;
    private JLabel Change;
    private JButton CONFIRMButton;
    private JTextArea Receipt;

    public ReceiptFrame(Order order, Member currentMember, double totalAfterDiscount, double payment, double change) {
        setTitle("Receipt Page");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);

        if (ReceiptPage == null) {
            JOptionPane.showMessageDialog(this, "ReceiptPage is null. Please check ReceiptFrame.form binding.");
            return;
        }

        setContentPane(ReceiptPage);
        setLocationRelativeTo(null);

        setupUI();

        if (Receipt != null) {
            Receipt.setText("");

            Payment paymentObj = createPayment(payment, change);
            Receipt receipt = new Receipt(order, paymentObj);
            Receipt.setText(receipt.printReceipt());

            if (currentMember != null) {
                Receipt.append("\nMember: " + currentMember.getName());
                Receipt.append("\nPoint Left: " + currentMember.getPoint());
            }
        }

        if (Total != null) Total.setText("Total: " + totalAfterDiscount);
        if (Payment != null) Payment.setText("Payment: " + payment);
        if (Change != null) Change.setText("Change: " + change);

        if (CONFIRMButton != null) {
            CONFIRMButton.addActionListener(e -> {
                order.calculateTotal();
                AppSession.salesReport.addOrder(order);
                AppSession.managementSystem.updateRevenueFromSales();
                new MenuFrame(false, "user");
                dispose();
            });
        }

        setVisible(true);
    }

    private void setupUI() {
        if (ReceiptPage != null) {
            ReceiptPage.setBorder(new EmptyBorder(5, 10, 5, 10));
        }
        styleButtonSafe(CONFIRMButton);
    }

    private Payment createPayment(double paid, double changeValue) {
        Payment payment = new Payment(paid);
        payment.calculateChange(paid - changeValue);
        return payment;
    }

    private void styleButtonSafe(JButton button) {
        if (button == null) return;
        button.setBorder(new EmptyBorder(5, 10, 5, 10));
        button.setFocusPainted(false);
    }
}