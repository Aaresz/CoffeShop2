import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ManagementFrame extends JFrame {
    private JPanel ManagementPage;
    private JLabel TitleLabel;

    private JLabel TotalOrdersTextLabel;
    private JLabel TotalRevenueTextLabel;
    private JLabel CostTextLabel;
    private JLabel RevenueTextLabel;
    private JLabel ProfitTextLabel;

    private JLabel TotalOrdersLabel;
    private JLabel TotalRevenueLabel;
    private JLabel CostLabel;
    private JLabel RevenueLabel;
    private JLabel ProfitLabel;

    private JTextField CostTextField;
    private JButton UpdateCostButton;
    private JButton ViewSalesReportButton;
    private JButton RefreshButton;
    private JButton BackButton;

    private final Color bgMain = new Color(217, 168, 131);
    private final Color bgPanel = new Color(232, 205, 181);
    private final Color bgButton = new Color(176, 132, 95);
    private final Color textBrown = new Color(108, 67, 40);
    private final Color borderBrown = new Color(120, 72, 40);
    private final Color fieldBg = new Color(245, 236, 226);

    public ManagementFrame() {
        setTitle("Management Page");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(760, 500);
        setLocationRelativeTo(null);

        buildUI();
        applyTheme();
        setupActions();
        refreshData();

        setContentPane(ManagementPage);
        setVisible(true);
    }

    private void buildUI() {
        ManagementPage = new JPanel(new BorderLayout(15, 15));
        ManagementPage.setBorder(new EmptyBorder(20, 20, 20, 20));
        ManagementPage.setBackground(bgMain);

        TitleLabel = new JLabel("MANAGEMENT PAGE", SwingConstants.CENTER);

        JPanel infoPanel = new JPanel(new GridLayout(5, 2, 12, 12));
        infoPanel.setOpaque(true);
        infoPanel.setBackground(bgPanel);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderBrown, 2),
                new EmptyBorder(15, 15, 15, 15)
        ));

        TotalOrdersTextLabel = new JLabel("Total Orders:");
        TotalRevenueTextLabel = new JLabel("Total Revenue:");
        CostTextLabel = new JLabel("Cost:");
        RevenueTextLabel = new JLabel("Revenue:");
        ProfitTextLabel = new JLabel("Profit:");

        TotalOrdersLabel = new JLabel("-");
        TotalRevenueLabel = new JLabel("-");
        CostLabel = new JLabel("-");
        RevenueLabel = new JLabel("-");
        ProfitLabel = new JLabel("-");

        infoPanel.add(TotalOrdersTextLabel);
        infoPanel.add(TotalOrdersLabel);
        infoPanel.add(TotalRevenueTextLabel);
        infoPanel.add(TotalRevenueLabel);
        infoPanel.add(CostTextLabel);
        infoPanel.add(CostLabel);
        infoPanel.add(RevenueTextLabel);
        infoPanel.add(RevenueLabel);
        infoPanel.add(ProfitTextLabel);
        infoPanel.add(ProfitLabel);

        JPanel editPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        editPanel.setOpaque(true);
        editPanel.setBackground(bgPanel);
        editPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderBrown, 2),
                new EmptyBorder(12, 12, 12, 12)
        ));

        JLabel newCostLabel = new JLabel("New Cost:");
        CostTextField = new JTextField();
        UpdateCostButton = new JButton("UPDATE COST");

        editPanel.add(newCostLabel);
        editPanel.add(CostTextField);
        editPanel.add(UpdateCostButton);

        JPanel centerPanel = new JPanel(new BorderLayout(12, 12));
        centerPanel.setOpaque(false);
        centerPanel.add(infoPanel, BorderLayout.CENTER);
        centerPanel.add(editPanel, BorderLayout.SOUTH);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 12, 12));
        buttonPanel.setOpaque(false);

        ViewSalesReportButton = new JButton("SALES REPORT");
        RefreshButton = new JButton("REFRESH");
        BackButton = new JButton("BACK");

        buttonPanel.add(ViewSalesReportButton);
        buttonPanel.add(RefreshButton);
        buttonPanel.add(BackButton);

        ManagementPage.add(TitleLabel, BorderLayout.NORTH);
        ManagementPage.add(centerPanel, BorderLayout.CENTER);
        ManagementPage.add(buttonPanel, BorderLayout.SOUTH);
    }

    private void applyTheme() {
        Font titleFont = new Font("UD Digi Kyokasho NK", Font.BOLD, 30);
        Font uiFont = new Font("UD Digi Kyokasho NK", Font.BOLD, 20);

        applyFontToAll(ManagementPage, uiFont);
        TitleLabel.setFont(titleFont);

        TitleLabel.setForeground(textBrown);

        TotalOrdersTextLabel.setForeground(textBrown);
        TotalRevenueTextLabel.setForeground(textBrown);
        CostTextLabel.setForeground(textBrown);
        RevenueTextLabel.setForeground(textBrown);
        ProfitTextLabel.setForeground(textBrown);

        TotalOrdersLabel.setForeground(textBrown);
        TotalRevenueLabel.setForeground(textBrown);
        CostLabel.setForeground(textBrown);
        RevenueLabel.setForeground(textBrown);
        ProfitLabel.setForeground(textBrown);

        CostTextField.setBackground(fieldBg);
        CostTextField.setForeground(textBrown);
        CostTextField.setCaretColor(textBrown);
        CostTextField.setBorder(BorderFactory.createLineBorder(borderBrown, 2));

        styleButton(UpdateCostButton);
        styleButton(ViewSalesReportButton);
        styleButton(RefreshButton);
        styleButton(BackButton);
    }

    private void setupActions() {
        UpdateCostButton.addActionListener(e -> {
            try {
                double cost = Double.parseDouble(CostTextField.getText().trim());
                AppSession.account.setCost(cost);
                AppSession.managementSystem.updateRevenueFromSales();
                refreshData();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid cost");
            }
        });

        ViewSalesReportButton.addActionListener(e -> {
            new SalesReportFrame();
            dispose();
        });

        RefreshButton.addActionListener(e -> refreshData());

        BackButton.addActionListener(e -> {
            new MenuFrame(true, "admin");
            dispose();
        });
    }

    private void refreshData() {
        AppSession.managementSystem.updateRevenueFromSales();

        TotalOrdersLabel.setText(String.valueOf(AppSession.salesReport.getTotalOrders()));
        TotalRevenueLabel.setText(String.valueOf(AppSession.salesReport.getTotalRevenue()));
        CostLabel.setText(String.valueOf(AppSession.account.getCost()));
        RevenueLabel.setText(String.valueOf(AppSession.account.getRevenue()));
        ProfitLabel.setText(String.valueOf(AppSession.account.getProfit()));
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