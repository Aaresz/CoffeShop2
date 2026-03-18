import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MenuFrame extends JFrame {
    private final boolean isAdmin;
    private final String username;

    private JPanel MenuPage;
    private JLabel TitleLabel;
    private JLabel UserLabel;
    private JButton OrderButton;
    private JButton ManagementButton;
    private JButton LogoutButton;

    private final Color bgMain = new Color(217, 168, 131);
    private final Color bgButton = new Color(176, 132, 95);
    private final Color textBrown = new Color(108, 67, 40);
    private final Color borderBrown = new Color(120, 72, 40);

    public MenuFrame(boolean isAdmin, String username) {
        this.isAdmin = isAdmin;
        this.username = username;

        setTitle("Menu Page");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(620, 420);
        setLocationRelativeTo(null);

        buildUI();
        applyTheme();
        setupActions();

        setContentPane(MenuPage);
        setVisible(true);
    }

    private void buildUI() {
        MenuPage = new JPanel(new BorderLayout(15, 15));
        MenuPage.setBorder(new EmptyBorder(20, 20, 20, 20));
        MenuPage.setBackground(bgMain);

        TitleLabel = new JLabel("PICK MENU PAGE", SwingConstants.CENTER);
        UserLabel = new JLabel("Login as: " + username, SwingConstants.CENTER);

        OrderButton = new JButton("ORDER SYSTEM");
        ManagementButton = new JButton("MANAGEMENT SYSTEM");
        LogoutButton = new JButton("LOGOUT");

        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 12, 12));
        centerPanel.setOpaque(false);
        centerPanel.add(OrderButton);
        centerPanel.add(ManagementButton);
        centerPanel.add(LogoutButton);

        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        topPanel.setOpaque(false);
        topPanel.add(TitleLabel);
        topPanel.add(UserLabel);

        MenuPage.add(topPanel, BorderLayout.NORTH);
        MenuPage.add(centerPanel, BorderLayout.CENTER);
    }

    private void applyTheme() {
        Font titleFont = new Font("UD Digi Kyokasho NK", Font.BOLD, 30);
        Font uiFont = new Font("UD Digi Kyokasho NK", Font.BOLD, 20);

        applyFontToAll(MenuPage, uiFont);
        TitleLabel.setFont(titleFont);

        TitleLabel.setForeground(textBrown);
        UserLabel.setForeground(textBrown);

        styleButton(OrderButton);
        styleButton(ManagementButton);
        styleButton(LogoutButton);

        if (!isAdmin) {
            ManagementButton.setEnabled(false);
        }
    }

    private void setupActions() {
        OrderButton.addActionListener(e -> {
            new OrderFrame();
            dispose();
        });

        ManagementButton.addActionListener(e -> {
            new ManagementFrame();
            dispose();
        });

        LogoutButton.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });
    }

    private void styleButton(JButton button) {
        button.setBackground(bgButton);
        button.setForeground(new Color(255, 244, 230));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(borderBrown, 2));
        button.setPreferredSize(new Dimension(250, 60));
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