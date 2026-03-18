import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SalesReportFrame extends JFrame {
    private JPanel SalesReportPage;
    private JTable SalesTable;
    private JLabel TotalOrdersLabel;
    private JLabel TotalRevenueLabel;
    private JButton BackButton;

    public SalesReportFrame() {
        setTitle("Sales Report");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

        buildUI();
        setupUI();
        loadTable();

        setContentPane(SalesReportPage);
        setVisible(true);
    }

    private void buildUI() {
        SalesReportPage = new JPanel(new BorderLayout(10, 10));
        SalesReportPage.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("SALES REPORT", SwingConstants.CENTER);

        SalesTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(SalesTable);

        JPanel bottomPanel = new JPanel(new GridLayout(1, 3, 10, 10));

        TotalOrdersLabel = new JLabel();
        TotalRevenueLabel = new JLabel();
        BackButton = new JButton("BACK");

        bottomPanel.add(TotalOrdersLabel);
        bottomPanel.add(TotalRevenueLabel);
        bottomPanel.add(BackButton);

        BackButton.addActionListener(e -> {
            new ManagementFrame();
            dispose();
        });

        SalesReportPage.add(title, BorderLayout.NORTH);
        SalesReportPage.add(scrollPane, BorderLayout.CENTER);
        SalesReportPage.add(bottomPanel, BorderLayout.SOUTH);
    }

    private void setupUI() {
        if (SalesReportPage != null) {
            SalesReportPage.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        }
        styleButtonSafe(BackButton);
    }

    private void loadTable() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Order No.");
        model.addColumn("Items");
        model.addColumn("Total");

        int index = 1;
        for (Order order : AppSession.salesReport.getOrders()) {
            StringBuilder itemsText = new StringBuilder();
            for (OrderItem item : order.getItems()) {
                itemsText.append(item.getProduct().getName())
                        .append(" [")
                        .append(item.getTemperature())
                        .append(", ")
                        .append(item.getSweetness())
                        .append("] x")
                        .append(item.getQuantity())
                        .append("  ");
            }

            model.addRow(new Object[]{
                    index,
                    itemsText.toString(),
                    order.getTotal()
            });
            index++;
        }

        if (SalesTable != null) {
            SalesTable.setModel(model);
        }

        if (TotalOrdersLabel != null) {
            TotalOrdersLabel.setText("Total Orders: " + AppSession.salesReport.getTotalOrders());
        }
        if (TotalRevenueLabel != null) {
            TotalRevenueLabel.setText("Total Revenue: " + AppSession.salesReport.getTotalRevenue());
        }
    }

    private void styleButtonSafe(JButton button) {
        if (button == null) return;
        button.setBorder(new EmptyBorder(5, 10, 5, 10));
        button.setFocusPainted(false);
    }
}