import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;

public class LoginFrame extends JFrame {
    private JPanel LoginPage;
    private JTextField UsernameTextField;
    private JPasswordField PasswordField;
    private JButton LoginButton;
    private JButton ClearButton;
    private JLabel TitleLabel;

    private final Color bgMain = new Color(217, 168, 131);
    private final Color bgButton = new Color(176, 132, 95);
    private final Color textBrown = new Color(108, 67, 40);
    private final Color borderBrown = new Color(120, 72, 40);

    public LoginFrame() {
        setTitle("Login Page");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(620, 430);
        setLocationRelativeTo(null);

        buildUI();
        setupActions();
        applyTheme();

        setContentPane(LoginPage);
        setVisible(true);
    }

    private void buildUI() {
        LoginPage = new JPanel(new BorderLayout(10, 10));
        LoginPage.setBorder(new EmptyBorder(18, 18, 18, 18));
        LoginPage.setBackground(bgMain);

        TitleLabel = new JLabel("LOGIN", SwingConstants.CENTER);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel userLabel = new JLabel("Username:");
        JLabel passLabel = new JLabel("Password:");

        UsernameTextField = new JTextField();
        PasswordField = new JPasswordField();

        Dimension fieldSize = new Dimension(320, 48);
        UsernameTextField.setPreferredSize(fieldSize);
        PasswordField.setPreferredSize(fieldSize);

        ClearButton = new JButton("CLEAR");
        LoginButton = new JButton("LOGIN");

        Dimension buttonSize = new Dimension(200, 52);
        ClearButton.setPreferredSize(buttonSize);
        LoginButton.setPreferredSize(buttonSize);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        centerPanel.add(TitleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        centerPanel.add(userLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        centerPanel.add(UsernameTextField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        centerPanel.add(passLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        centerPanel.add(PasswordField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        buttonPanel.setOpaque(false);
        buttonPanel.add(ClearButton);
        buttonPanel.add(LoginButton);

        LoginPage.add(centerPanel, BorderLayout.CENTER);
        LoginPage.add(buttonPanel, BorderLayout.SOUTH);
    }

    private void setupActions() {
        ClearButton.addActionListener(e -> {
            UsernameTextField.setText("");
            PasswordField.setText("");
        });

        LoginButton.addActionListener(e -> login());
    }

    private void login() {
        String username = UsernameTextField.getText().trim();
        String password = new String(PasswordField.getPassword()).trim();

        if (username.equals("admin") && password.equals("1234")) {
            new MenuFrame(true, username);
            dispose();
            return;
        }

        try {
            User user = new User("", "");
            if (user.login(username, password)) {
                new MenuFrame(false, username);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Incorrect username or password!");
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Cannot read user.txt");
        }
    }

    private void applyTheme() {
        Font titleFont = new Font("UD Digi Kyokasho N", Font.BOLD, 34);
        Font uiFont = new Font("UD Digi Kyokasho N", Font.BOLD, 20);

        TitleLabel.setFont(titleFont);
        TitleLabel.setForeground(textBrown);

        applyFontToAll(LoginPage, uiFont);

        TitleLabel.setFont(titleFont);

        UsernameTextField.setBackground(new Color(245, 236, 226));
        PasswordField.setBackground(new Color(245, 236, 226));

        UsernameTextField.setForeground(textBrown);
        PasswordField.setForeground(textBrown);

        UsernameTextField.setBorder(BorderFactory.createLineBorder(borderBrown, 2));
        PasswordField.setBorder(BorderFactory.createLineBorder(borderBrown, 2));

        styleButton(ClearButton);
        styleButton(LoginButton);
    }

    private void styleButton(JButton button) {
        button.setBackground(bgButton);
        button.setForeground(new Color(255, 244, 230));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(borderBrown, 2));
    }

    private void applyFontToAll(Component component, Font font) {
        component.setFont(font);
        if (component instanceof Container) {
            for (Component child : ((Container) component).getComponents()) {
                applyFontToAll(child, font);
            }
        }
    }
}