import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Menu extends JFrame {
    private Map<String, List<Product>> categories;
    private int selectedProductCount;
    private JTextArea cartTextArea;
    private DefaultTableModel cartTableModel;




    public Menu() {
        super("Вашият онлайн магазин");
        initializeCategories();
        initializeGUI();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void initializeCategories() {
        categories = new HashMap<>();

        categories.put("Телефони", List.of(
                new Product("Айфон 11", 800, "iphone11.jpg"),
                new Product("Самсунг З Флип", 1200, "samsung_flip.jpg"),
                new Product("Айфон 15", 2000, "iphone15.jpg")
        ));

        categories.put("Коли", List.of(
                new Product("Голф 8 Р", 50000, "golf8r.jpg"),
                new Product("Ауди RS6", 200000, "audi_rs6.jpg"),
                new Product("БМВ M2", 80000, "bmw_m2.jpg")
        ));

        categories.put("Дрехи", List.of(
                new Product("Блуза", 30, "blouse.jpg"),
                new Product("Яке", 70, "jacket.jpg"),
                new Product("Дънки", 10, "jeans.jpg")
        ));
    }

    private void initializeGUI() {
        setLayout(new GridLayout(categories.size() + 1, 1));

        for (String category : categories.keySet()) {
            JPanel categoryPanel = createCategoryPanel(category);
            add(categoryPanel);
        }

        JButton viewCartButton = new JButton("Количка");
        viewCartButton.addActionListener(this::viewCart);
        add(viewCartButton);

        cartTextArea = new JTextArea(10, 20);
        add(new JScrollPane(cartTextArea));

        cartTableModel = new DefaultTableModel();
        cartTableModel.addColumn("Име на продукт");
        cartTableModel.addColumn("Количество");
        cartTableModel.addColumn("Единична цена");
        cartTableModel.addColumn("Обща цена");
    }

    private JPanel createCategoryPanel(String categoryName) {
        JPanel categoryPanel = new JPanel(new BorderLayout());

        JLabel categoryLabel = new JLabel(categoryName);
        categoryPanel.add(categoryLabel, BorderLayout.NORTH);

        JList<String> productList = new JList<>();
        DefaultListModel<String> productListModel = new DefaultListModel<>();
        List<Product> products = categories.get(categoryName);

        for (Product product : products) {
            productListModel.addElement(product.toString());
        }

        productList.setModel(productListModel);
        categoryPanel.add(new JScrollPane(productList), BorderLayout.CENTER);

        JButton addToCartButton = new JButton("Добави в количка");
        addToCartButton.addActionListener(e -> addToCart(productList));
        categoryPanel.add(addToCartButton, BorderLayout.SOUTH);

        return categoryPanel;
    }

    private void addToCart(JList<String> productList) {
        String selectedProduct = productList.getSelectedValue();
        if (selectedProduct != null) {
            int quantity = Integer.parseInt(JOptionPane.showInputDialog("Въведете количество:"));
            String[] parts = selectedProduct.split(" - \\$");
            String productName = parts[0];
            double productPrice = Double.parseDouble(parts[1]);

            boolean productAlreadyInCart = false;


            for (int i = 0; i < cartTableModel.getRowCount(); i++) {
                if (cartTableModel.getValueAt(i, 0).equals(productName)) {
                    int currentQuantity = (int) cartTableModel.getValueAt(i, 1);
                    cartTableModel.setValueAt(currentQuantity + quantity, i, 1);
                    cartTableModel.setValueAt(currentQuantity * productPrice, i, 3);
                    productAlreadyInCart = true;
                    break;
                }
            }

            if (!productAlreadyInCart) {
                cartTextArea.append(productName + " - $" + productPrice + " x " + quantity + "\n");
                cartTableModel.addRow(new Object[]{productName, quantity, productPrice, quantity * productPrice});
            }

            selectedProductCount += quantity;
            System.out.println("Добавено в количката: " + selectedProduct);
        } else {
            System.out.println("Моля, изберете продукт от списъка.");
        }
    }

    private void viewCart(ActionEvent e) {
        JDialog cartDialog = new JDialog(this, "Количка", true);
        cartDialog.setLayout(new BorderLayout());

        JTable cartTable = new JTable(cartTableModel);
        JScrollPane tableScrollPane = new JScrollPane(cartTable);
        cartDialog.add(tableScrollPane, BorderLayout.CENTER);

        double totalPrice = 0;
        for (int i = 0; i < cartTableModel.getRowCount(); i++) {
            totalPrice += (double) cartTableModel.getValueAt(i, 3);
        }
        cartDialog.add(new JLabel("Крайна цена: $" + totalPrice), BorderLayout.SOUTH);

        cartTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    JTable target = (JTable) e.getSource();
                    int row = target.getSelectedRow();
                    int column = target.getSelectedColumn();
                    if (column == 1) {
                        int quantity = Integer.parseInt(JOptionPane.showInputDialog("Променете количество:"));
                        cartTableModel.setValueAt(quantity, row, column);
                        double price = (double) cartTableModel.getValueAt(row, 2);
                        cartTableModel.setValueAt(quantity * price, row, 3);

                        updateCartTextArea();
                    }
                }
            }
        });

        JButton creditCardButton = new JButton("Плащане с кредитна/дебитна карта");
        JButton payPalButton = new JButton("Плащане с PayPal");

        creditCardButton.addActionListener(evt -> generateInvoiceAndClose());
        payPalButton.addActionListener(evt -> generateInvoiceAndClose());

        JPanel paymentPanel = new JPanel();
        paymentPanel.add(creditCardButton);
        paymentPanel.add(payPalButton);

        cartDialog.add(paymentPanel, BorderLayout.NORTH);

        cartDialog.pack();
        cartDialog.setLocationRelativeTo(this);
        cartDialog.setVisible(true);
    }

    private void generateInvoiceAndClose() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("invoice.txt"))) {
            for (int i = 0; i < cartTableModel.getRowCount(); i++) {
                String productName = (String) cartTableModel.getValueAt(i, 0);
                int quantity = (int) cartTableModel.getValueAt(i, 1);
                double price = (double) cartTableModel.getValueAt(i, 2);
                writer.write(productName + " - " + quantity + " броя - $" + price + " на брой\n");
            }

            double totalPrice = 0;
            for (int i = 0; i < cartTableModel.getRowCount(); i++) {
                totalPrice += (double) cartTableModel.getValueAt(i, 3);
            }
            writer.write("\nКрайна цена за фактуриране: $" + totalPrice);
        } catch (IOException e) {
            e.printStackTrace();
        }

        JOptionPane.showMessageDialog(this, "Фактура е генерирана. Благодарим ви за пазаруването!");
        System.exit(0);
    }

    private void updateCartTextArea() {
        cartTextArea.setText("");
        for (int i = 0; i < cartTableModel.getRowCount(); i++) {
            String productName = (String) cartTableModel.getValueAt(i, 0);
            int quantity = (int) cartTableModel.getValueAt(i, 1);
            double price = (double) cartTableModel.getValueAt(i, 2);
            cartTextArea.append(productName + " - $" + price + " x " + quantity + "\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Menu::new);
    }
}
