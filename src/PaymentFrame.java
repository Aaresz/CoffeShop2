import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.io.IOException;

public class PaymentFrame extends JFrame {
    private double total;
    private Order order;
    private double discount = 0.0;
    private double totalAfterDiscount;
    private double payment = 0.0;
    private double change = 0.0;

    private int newPoint;
    private int usePoint;
    private int earnPoint;

    private Member currentMember;

    private JPanel PaymentPage;
    private JButton SearchButton;
    private JButton MemberRegisterButton;
    private JLabel TotalPrice;
    private JLabel Discount;
    private JLabel Payment;
    private JLabel Change;
    private JButton CONFIRMButton;
    private JTextField PhoneNumberTextField;
    private JLabel TotalAfterDiscount;
    private JTextField CustomerPayTextField;
    private JButton PhoneNumberClearButton;
    private JTextField PointToUseTextField;
    private JButton PointUseClearButton;
    private JButton CONFIRMUSEPOINTButton;
    private JButton CustomerClearButton;
    private JLabel MemberName;
    private JLabel MemberPhoneNumber;
    private JLabel PointAmount;
    private JLabel Discountable;
    private JButton CONFIRMPAYMENTButton;

    public PaymentFrame(Order order, double total) {
        this.order = order;
        this.total = total;
        this.totalAfterDiscount = total;

        setTitle("Payment Page");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);

        if (PaymentPage == null) {
            JOptionPane.showMessageDialog(this, "PaymentPage is null. Please check PaymentFrame.form binding.");
            return;
        }

        setContentPane(PaymentPage);
        setLocationRelativeTo(null);

        setupUI();
        setupValues();
        setupActions();

        setVisible(true);
    }

    private void setupUI() {
        if (PaymentPage != null) {
            PaymentPage.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        }

        if (CustomerPayTextField != null) {
            CustomerPayTextField.setBorder(new EmptyBorder(5, 10, 5, 10));
        }
        if (PointToUseTextField != null) {
            PointToUseTextField.setBorder(new EmptyBorder(5, 10, 5, 10));
        }
        if (PhoneNumberTextField != null) {
            PhoneNumberTextField.setBorder(new EmptyBorder(5, 10, 5, 10));
        }

        styleButtonSafe(PhoneNumberClearButton);
        styleButtonSafe(CONFIRMPAYMENTButton);
        styleButtonSafe(CONFIRMUSEPOINTButton);
        styleButtonSafe(PointUseClearButton);
        styleButtonSafe(SearchButton);
        styleButtonSafe(MemberRegisterButton);
        styleButtonSafe(CONFIRMButton);
        styleButtonSafe(CustomerClearButton);
    }

    private void setupValues() {
        if (MemberName != null) MemberName.setText("Member Name: -");
        if (MemberPhoneNumber != null) MemberPhoneNumber.setText("Member Phone Number: -");
        if (PointAmount != null) PointAmount.setText("Point Amount: -");
        if (Discountable != null) Discountable.setText("Discountable: 0.0 Baht");

        if (Discount != null) Discount.setText("Discount: " + discount);
        if (TotalPrice != null) TotalPrice.setText("Total: " + total);
        if (TotalAfterDiscount != null) TotalAfterDiscount.setText("Total After Discount: " + totalAfterDiscount);
        if (Payment != null) Payment.setText("Payment: " + payment);
        if (Change != null) Change.setText("Change: " + change);
    }

    private void setupActions() {
        if (MemberRegisterButton != null) {
            MemberRegisterButton.addActionListener(e -> {
                new MembershipFrame(order, total);
                dispose();
            });
        }

        if (SearchButton != null) {
            SearchButton.addActionListener(e -> searchMember());
        }

        if (PhoneNumberClearButton != null) {
            PhoneNumberClearButton.addActionListener(e -> {
                if (PhoneNumberTextField != null) PhoneNumberTextField.setText("");
            });
        }

        if (PointUseClearButton != null) {
            PointUseClearButton.addActionListener(e -> {
                if (PointToUseTextField != null) PointToUseTextField.setText("");
            });
        }

        if (CustomerClearButton != null) {
            CustomerClearButton.addActionListener(e -> {
                if (CustomerPayTextField != null) CustomerPayTextField.setText("");
            });
        }

        if (CONFIRMUSEPOINTButton != null) {
            CONFIRMUSEPOINTButton.addActionListener(e -> usePoint());
        }

        if (CONFIRMPAYMENTButton != null) {
            CONFIRMPAYMENTButton.addActionListener(e -> confirmPayment());
        }

        if (CONFIRMButton != null) {
            CONFIRMButton.addActionListener(e -> {
                if (payment <= 0) {
                    JOptionPane.showMessageDialog(this, "Please confirm payment first");
                    return;
                }
                new ReceiptFrame(order, currentMember, totalAfterDiscount, payment, change);
                dispose();
            });
        }
    }

    private void searchMember() {
        try {
            String phone = PhoneNumberTextField != null ? PhoneNumberTextField.getText().trim() : "";
            Member tempMember = new Member("", "000000", "", 0);
            currentMember = tempMember.isExistingMember(phone);

            if (currentMember == null) {
                JOptionPane.showMessageDialog(this, "This user doesn't exist");
                if (PhoneNumberTextField != null) PhoneNumberTextField.setText("");
                return;
            }

            order.setMember(currentMember);

            if (MemberName != null) MemberName.setText("Member Name: " + currentMember.getName());
            if (MemberPhoneNumber != null) MemberPhoneNumber.setText("Member Phone Number: " + currentMember.getUsername());
            if (PointAmount != null) PointAmount.setText("Point Amount: " + currentMember.getPoint());

            double discountable = currentMember.getPoint() / 5.0;
            if (Discountable != null) Discountable.setText("Discountable: " + discountable + " Baht");

        } catch (IOException ex){
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void usePoint() {
        if (currentMember == null) {
            JOptionPane.showMessageDialog(this, "Please search member first");
            return;
        }

        try {
            String pointText = PointToUseTextField != null ? PointToUseTextField.getText().trim() : "";
            double discountable = currentMember.getPoint() / 5.0;
            double pointBaht = Double.parseDouble(pointText);

            if (pointBaht > discountable) {
                JOptionPane.showMessageDialog(this, "Point exceed discountable");
                if (PointToUseTextField != null) PointToUseTextField.setText("");
                return;
            }

            if (pointBaht > total) {
                JOptionPane.showMessageDialog(this, "Discount cannot exceed total");
                if (PointToUseTextField != null) PointToUseTextField.setText("");
                return;
            }

            discount = pointBaht;
            totalAfterDiscount = total - discount;

            if (Discount != null) Discount.setText("Discount: " + discount);
            if (TotalAfterDiscount != null) TotalAfterDiscount.setText("Total After Discount: " + totalAfterDiscount);
            if (PointToUseTextField != null) PointToUseTextField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid point");
        }
    }

    private void confirmPayment() {
        try {
            String payText = CustomerPayTextField != null ? CustomerPayTextField.getText().trim() : "";
            payment = Double.parseDouble(payText);

            if (payment < totalAfterDiscount) {
                JOptionPane.showMessageDialog(this, "Customer pay is not enough");
                return;
            }

            change = payment - totalAfterDiscount;

            if (Payment != null) Payment.setText("Payment: " + payment);
            if (Change != null) Change.setText("Change: " + change);

            if (currentMember != null) {
                earnPoint = (int) (totalAfterDiscount / 5);
                usePoint = (int) (discount * 5);
                newPoint = currentMember.getPoint() - usePoint + earnPoint;

                if (newPoint < 0) newPoint = 0;

                currentMember.setPoints(newPoint);
                currentMember.updateInfo(currentMember.getUsername(), newPoint);

                if (PointAmount != null) PointAmount.setText("Point Amount: " + currentMember.getPoint());
                if (Discountable != null) {
                    Discountable.setText("Discountable: " + (currentMember.getPoint() / 5.0) + " Baht");
                }
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid payment");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Point update error");
        }
    }

    private void styleButtonSafe(JButton button) {
        if (button == null) return;
        button.setBorder(new EmptyBorder(5, 10, 5, 10));
        button.setFocusPainted(false);
    }
}