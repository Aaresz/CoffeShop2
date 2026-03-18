import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class OrderFrame extends JFrame {
    private final ArrayList<OrderItem> list = new ArrayList<>();
    private final Order order = new Order(list);

    private String selectedMenu = "";
    private double price = 0;
    private String temp = "COLD";
    private String sweet = "100%";

    private JPanel OrderPage;
    private JPanel WESTSIDE;
    private JPanel EASTSIDE;
    private JPanel OPTION;
    private JPanel TOTAL;
    private JButton MochaButton;
    private JButton MilkTeaButton;
    private JButton LycheeSodaButton;
    private JButton PeachSodaButton;
    private JButton MelonSodaButton;
    private JButton LemonSodaButton;
    private JButton ThaiTeaButton;
    private JButton GreenTeaButton;
    private JButton LatteButton;
    private JButton AmericanoButton;
    private JButton EspressoButton;
    private JButton CappuccinoButton;
    private JRadioButton HOTRadioButton;
    private JRadioButton COLDRadioButton;
    private JRadioButton a100RadioButton;
    private JRadioButton a75RadioButton;
    private JRadioButton a0RadioButton;
    private JRadioButton a50RadioButton;
    private JRadioButton a25RadioButton;
    private JButton ADDButton;
    private JTable OrderTable;
    private JButton CONFIRMButton;
    private JLabel TotalPrice;
    private JButton DELETEButton;
    private JButton CLEARORDERButton;
    private JPanel Americano;
    private JPanel Espresso;
    private JPanel Cappuccino;
    private JPanel Mocha;
    private JPanel PeachSoda;
    private JPanel LycheeSoda;
    private JPanel LemonSoda;
    private JPanel MelonSoda;
    private JPanel Latte;
    private JPanel MilkTea;
    private JPanel ThaiTea;
    private JPanel GreenTea;
    private JLabel MENU;
    private JPanel WEST;
    private JScrollPane Scroll;

    private DefaultTableModel model;

    public OrderFrame() {
        setTitle("Order Page");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);

        if (OrderPage == null) {
            JOptionPane.showMessageDialog(this, "OrderPage is null. Please check OrderFrame.form binding.");
            return;
        }

        setContentPane(OrderPage);
        setLocationRelativeTo(null);

        setupUI();
        setupTable();
        setupButtons();
        updateTotal();

        setVisible(true);
    }

    private void setupUI() {
        if (WEST != null) {
            WEST.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        }

        if (WESTSIDE != null) {
            WESTSIDE.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            WESTSIDE.setLayout(new GridLayout(3, 4, 10, 10));

            addPanelIfReady(WESTSIDE, Americano);
            addPanelIfReady(WESTSIDE, Espresso);
            addPanelIfReady(WESTSIDE, Cappuccino);
            addPanelIfReady(WESTSIDE, Mocha);
            addPanelIfReady(WESTSIDE, Latte);
            addPanelIfReady(WESTSIDE, GreenTea);
            addPanelIfReady(WESTSIDE, ThaiTea);
            addPanelIfReady(WESTSIDE, MilkTea);
            addPanelIfReady(WESTSIDE, LemonSoda);
            addPanelIfReady(WESTSIDE, MelonSoda);
            addPanelIfReady(WESTSIDE, PeachSoda);
            addPanelIfReady(WESTSIDE, LycheeSoda);
        }

        stylePanelSafe(Americano, AmericanoButton);
        stylePanelSafe(Espresso, EspressoButton);
        stylePanelSafe(Cappuccino, CappuccinoButton);
        stylePanelSafe(Mocha, MochaButton);
        stylePanelSafe(Latte, LatteButton);
        stylePanelSafe(GreenTea, GreenTeaButton);
        stylePanelSafe(ThaiTea, ThaiTeaButton);
        stylePanelSafe(MilkTea, MilkTeaButton);
        stylePanelSafe(LemonSoda, LemonSodaButton);
        stylePanelSafe(MelonSoda, MelonSodaButton);
        stylePanelSafe(PeachSoda, PeachSodaButton);
        stylePanelSafe(LycheeSoda, LycheeSodaButton);

        if (OPTION != null) {
            OPTION.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        }

        if (TOTAL != null) {
            TOTAL.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        }

        ButtonGroup sweetnessGroup = new ButtonGroup();
        addRadioIfReady(sweetnessGroup, a100RadioButton);
        addRadioIfReady(sweetnessGroup, a75RadioButton);
        addRadioIfReady(sweetnessGroup, a50RadioButton);
        addRadioIfReady(sweetnessGroup, a25RadioButton);
        addRadioIfReady(sweetnessGroup, a0RadioButton);

        ButtonGroup temperatureGroup = new ButtonGroup();
        addRadioIfReady(temperatureGroup, HOTRadioButton);
        addRadioIfReady(temperatureGroup, COLDRadioButton);

        if (COLDRadioButton != null) COLDRadioButton.setSelected(true);
        if (a100RadioButton != null) a100RadioButton.setSelected(true);

        styleButtonSafe(ADDButton);
        styleButtonSafe(DELETEButton);
        styleButtonSafe(CLEARORDERButton);
        styleButtonSafe(CONFIRMButton);
    }

    private void setupTable() {
        if (OrderTable == null) return;

        model = new DefaultTableModel();
        model.addColumn("Menu");
        model.addColumn("Temp");
        model.addColumn("Sweet");
        model.addColumn("Price");
        OrderTable.setModel(model);
    }

    private void setupButtons() {
        bindMenuButton(AmericanoButton, "Americano", 65);
        bindMenuButton(EspressoButton, "Espresso", 55);
        bindMenuButton(CappuccinoButton, "Cappuccino", 60);
        bindMenuButton(MochaButton, "Mocha", 65);
        bindMenuButton(LatteButton, "Latte", 65);
        bindMenuButton(GreenTeaButton, "Green Tea", 50);
        bindMenuButton(ThaiTeaButton, "Thai Tea", 45);
        bindMenuButton(MilkTeaButton, "Milk Tea", 45);
        bindMenuButton(LemonSodaButton, "Lemon Soda", 40);
        bindMenuButton(MelonSodaButton, "Melon Soda", 40);
        bindMenuButton(PeachSodaButton, "Peach Soda", 40);
        bindMenuButton(LycheeSodaButton, "Lychee Soda", 40);

        if (ADDButton != null) {
            ADDButton.addActionListener(e -> addSelectedItem());
        }

        if (DELETEButton != null) {
            DELETEButton.addActionListener(e -> {
                if (OrderTable == null || model == null) return;

                int row = OrderTable.getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(this, "Please select item");
                    return;
                }
                order.removeItem(row);
                model.removeRow(row);
                updateTotal();
            });
        }

        if (CLEARORDERButton != null) {
            CLEARORDERButton.addActionListener(e -> {
                order.clearItems();
                if (model != null) model.setRowCount(0);
                updateTotal();
            });
        }

        if (CONFIRMButton != null) {
            CONFIRMButton.addActionListener(e -> {
                if (order.getItems().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please add menu first");
                    return;
                }
                new PaymentFrame(order, order.calculateTotal());
                dispose();
            });
        }
    }

    private void bindMenuButton(JButton button, String menu, double menuPrice) {
        if (button != null) {
            button.addActionListener(e -> selectMenu(menu, menuPrice));
        }
    }

    private void selectMenu(String menu, double menuPrice) {
        selectedMenu = menu;
        price = menuPrice;
    }

    private void addSelectedItem() {
        if (selectedMenu.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select menu");
            return;
        }

        temp = (HOTRadioButton != null && HOTRadioButton.isSelected()) ? "HOT" : "COLD";

        if (a100RadioButton != null && a100RadioButton.isSelected()) sweet = "100%";
        else if (a75RadioButton != null && a75RadioButton.isSelected()) sweet = "75%";
        else if (a50RadioButton != null && a50RadioButton.isSelected()) sweet = "50%";
        else if (a25RadioButton != null && a25RadioButton.isSelected()) sweet = "25%";
        else sweet = "0%";

        Product product = new Product(selectedMenu, price, 100);
        order.addItem(product, 1, temp, sweet);

        if (model != null) {
            model.addRow(new Object[]{selectedMenu, temp, sweet, price});
        }
        updateTotal();
    }

    private void updateTotal() {
        if (TotalPrice != null) {
            TotalPrice.setText("Total: " + order.calculateTotal());
        }
    }

    private void styleButtonSafe(JButton button) {
        if (button == null) return;
        button.setBorder(new EmptyBorder(5, 10, 5, 10));
        button.setFocusPainted(false);
    }

    private void stylePanelSafe(JPanel panel, JButton button) {
        if (panel != null) {
            panel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        }
        styleButtonSafe(button);
    }

    private void addPanelIfReady(JPanel parent, JPanel child) {
        if (parent != null && child != null) {
            parent.add(child);
        }
    }

    private void addRadioIfReady(ButtonGroup group, JRadioButton radioButton) {
        if (group != null && radioButton != null) {
            group.add(radioButton);
        }
    }

    private void createUIComponents() {
        // leave empty for IntelliJ GUI Designer
    }
}