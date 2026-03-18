import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.io.IOException;

public class MembershipFrame extends JFrame {
    private final Order order;
    private final double total;

    private JPanel MembershipPage;
    private JTextField NameTextField;
    private JButton NameClearButton;
    private JButton PhoneNumberClearButton;
    private JTextField PhoneNumberTextField;
    private JButton CONFIRMButton;
    private JButton CANCELButton;

    public MembershipFrame(Order order, double total) {
        this.order = order;
        this.total = total;

        setTitle("Membership Register Page");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);

        if (MembershipPage == null) {
            JOptionPane.showMessageDialog(this, "MembershipPage is null. Please check MembershipFrame.form binding.");
            return;
        }

        setContentPane(MembershipPage);
        setLocationRelativeTo(null);

        setupUI();
        setupActions();

        setVisible(true);
    }

    private void setupUI() {
        if (MembershipPage != null) {
            MembershipPage.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        }

        if (NameTextField != null) {
            NameTextField.setBorder(new EmptyBorder(5, 10, 5, 10));
        }

        if (PhoneNumberTextField != null) {
            PhoneNumberTextField.setBorder(new EmptyBorder(5, 10, 5, 10));
        }

        styleButtonSafe(NameClearButton);
        styleButtonSafe(PhoneNumberClearButton);
        styleButtonSafe(CANCELButton);
        styleButtonSafe(CONFIRMButton);
    }

    private void setupActions() {
        if (NameClearButton != null) {
            NameClearButton.addActionListener(e -> {
                if (NameTextField != null) NameTextField.setText("");
            });
        }

        if (PhoneNumberClearButton != null) {
            PhoneNumberClearButton.addActionListener(e -> {
                if (PhoneNumberTextField != null) PhoneNumberTextField.setText("");
            });
        }

        if (CANCELButton != null) {
            CANCELButton.addActionListener(e -> {
                new PaymentFrame(order, total);
                dispose();
            });
        }

        if (CONFIRMButton != null) {
            CONFIRMButton.addActionListener(e -> registerMember());
        }
    }

    private void registerMember() {
        String name = NameTextField != null ? NameTextField.getText().trim() : "";
        String phoneNumber = PhoneNumberTextField != null ? PhoneNumberTextField.getText().trim() : "";

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter name");
            return;
        }

        if (phoneNumber.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter phone number");
            return;
        }

        if (!phoneNumber.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "Phone number must be 10 digits");
            return;
        }

        Member member = new Member(phoneNumber, "000000", name, 0);

        try {
            Member found = member.isExistingMember(phoneNumber);

            if (found != null) {
                JOptionPane.showMessageDialog(this, "This user already exists");
                if (PhoneNumberTextField != null) PhoneNumberTextField.setText("");
                return;
            }

            member.registerMember(phoneNumber, "000000", name);

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error");
            return;
        }

        new PaymentFrame(order, total);
        dispose();
    }

    private void styleButtonSafe(JButton button) {
        if (button == null) return;
        button.setBorder(new EmptyBorder(5, 10, 5, 10));
        button.setFocusPainted(false);
    }
}