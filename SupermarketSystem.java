// import javax.swing.*;
// import javax.swing.border.EmptyBorder;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;
// import java.awt.event.ActionEvent;
// import java.awt.event.ActionListener;
// import java.util.ArrayList;
// import java.util.HashMap;

// class Product {
//     String name;
//     double price;
//     int quantity;

//     public Product(String name, double price, int quantity) {
//         this.name = name;
//         this.price = price;
//         this.quantity = quantity;
//     }

//     public String getName() {
//         return name;
//     }

//     public void setName(String name) {
//         this.name = name;
//     }

//     public double getPrice() {
//         return price;
//     }

//     public void setPrice(double price) {
//         this.price = price;
//     }

//     public int getQuantity() {
//         return quantity;
//     }

//     public void setQuantity(int quantity) {
//         this.quantity = quantity;
//     }
// }

// public class SupermarketSystem {
//     private HashMap<String, String> users = new HashMap<>(); // Stores user credentials
//     private ArrayList<Product> products = new ArrayList<>();
//     private DefaultTableModel tableModel;
//     private int selectedRow = -1;  // For tracking selected row for updating

//     public static void main(String[] args) {
//         SwingUtilities.invokeLater(SupermarketSystem::new); // Ensure GUI creation is on the Event Dispatch Thread
//     }

//     public SupermarketSystem() {
//         showLoginSignupScreen(); // Show login/signup before the supermarket system
//     }

//     // Method to show login/signup screen
//     private void showLoginSignupScreen() {
//         JFrame frame = new JFrame("Login / Signup");
//         frame.setSize(450, 500);  // Set the size of the frame
//         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         frame.setLocationRelativeTo(null);  // Center the frame on the screen
//         frame.getContentPane().setBackground(Color.decode("#F5F7FF"));

//         JPanel mainPanel = new JPanel();
//         mainPanel.setBorder(new EmptyBorder(30, 30, 30, 30));  // Padding around the main panel
//         mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
//         mainPanel.setBackground(Color.WHITE);
//         mainPanel.setBorder(BorderFactory.createCompoundBorder(
//                 BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
//                 new EmptyBorder(30, 40, 30, 40)
//         ));

//         JLabel logo = new JLabel("Invoicee", SwingConstants.CENTER);
//         logo.setFont(new Font("Arial", Font.BOLD, 24));
//         logo.setForeground(Color.decode("#3F51B5"));
//         logo.setAlignmentX(Component.CENTER_ALIGNMENT);
//         mainPanel.add(logo);

//         JLabel loginTitle = new JLabel("Login", SwingConstants.CENTER);
//         loginTitle.setFont(new Font("Arial", Font.BOLD, 18));
//         loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
//         loginTitle.setBorder(new EmptyBorder(20, 0, 20, 0));
//         mainPanel.add(loginTitle);

//         JTextField userField = new JTextField(15);
//         userField.setFont(new Font("Arial", Font.PLAIN, 14));
//         userField.setBorder(BorderFactory.createTitledBorder("Email"));

//         JPasswordField passField = new JPasswordField(15);
//         passField.setFont(new Font("Arial", Font.PLAIN, 14));
//         passField.setBorder(BorderFactory.createTitledBorder("Password"));

//         JButton loginButton = new JButton("Login");
//         styleButton(loginButton, "#3F51B5", "#FFFFFF");

//         JButton signupButton = new JButton("Sign Up");
//         styleButton(signupButton, "#FFFFFF", "#3F51B5");
//         signupButton.setBorder(BorderFactory.createLineBorder(Color.decode("#3F51B5")));

//         JCheckBox rememberMe = new JCheckBox("Remember Me");
//         rememberMe.setBackground(Color.WHITE);
//         rememberMe.setFont(new Font("Arial", Font.PLAIN, 12));

//         JPanel formPanel = new JPanel();
//         formPanel.setLayout(new GridLayout(5, 1, 10, 10));  // Grid layout with 5 rows and spacing
//         formPanel.setBackground(Color.WHITE);
//         formPanel.add(userField);
//         formPanel.add(passField);
//         formPanel.add(rememberMe);
//         formPanel.add(loginButton);
//         formPanel.add(signupButton);

//         mainPanel.add(formPanel);

//         JLabel notRegistered = new JLabel("Not registered yet? Create an account", SwingConstants.CENTER);
//         notRegistered.setFont(new Font("Arial", Font.PLAIN, 12));
//         notRegistered.setBorder(new EmptyBorder(10, 0, 10, 0));
//         notRegistered.setAlignmentX(Component.CENTER_ALIGNMENT);
//         mainPanel.add(notRegistered);

//         frame.add(mainPanel);
//         frame.setVisible(true);

//         loginButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 String username = userField.getText();
//                 String password = new String(passField.getPassword());

//                 if (validateLogin(username, password)) {
//                     JOptionPane.showMessageDialog(frame, "Login successful", "Success", JOptionPane.INFORMATION_MESSAGE);
//                     frame.dispose();  // Close login window
//                     showSupermarketSystem(); // Open supermarket system
//                 } else {
//                     JOptionPane.showMessageDialog(frame, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
//                 }
//             }
//         });

//         signupButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 String username = userField.getText();
//                 String password = new String(passField.getPassword());

//                 if (validateSignup(username, password)) {
//                     users.put(username, password);  // Store new user
//                     JOptionPane.showMessageDialog(frame, "Signup successful! Please login.", "Success", JOptionPane.INFORMATION_MESSAGE);
//                     frame.dispose();  // Close signup window
//                     showLoginSignupScreen();  // Reopen login window
//                 } else {
//                     JOptionPane.showMessageDialog(frame, "Invalid signup details!", "Error", JOptionPane.ERROR_MESSAGE);
//                 }
//             }
//         });
//     }

//     private void styleButton(JButton button, String bgColor, String fgColor) {
//         button.setBackground(Color.decode(bgColor));
//         button.setForeground(Color.decode(fgColor));
//         button.setFont(new Font("Arial", Font.BOLD, 14));
//         button.setFocusPainted(false);
//         button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
//     }

//     private boolean validateLogin(String username, String password) {
//         if (username.isEmpty() || password.isEmpty()) {
//             return false;
//         }
//         return users.containsKey(username) && users.get(username).equals(password);
//     }

//     private boolean validateSignup(String username, String password) {
//         if (username.isEmpty() || password.isEmpty()) {
//             return false;
//         }
//         return !users.containsKey(username);
//     }

//     private void showSupermarketSystem() {
//         JFrame frame = new JFrame("Supermarket Management System");
//         frame.setSize(800, 500);
//         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         frame.setLocationRelativeTo(null);

//         JPanel mainPanel = new JPanel(new BorderLayout());
//         mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

//         JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
//         inputPanel.setBorder(BorderFactory.createTitledBorder("Product Information"));

//         JLabel nameLabel = new JLabel("Product Name:");
//         JTextField nameField = new JTextField(10);
//         JLabel priceLabel = new JLabel("Price:");
//         JTextField priceField = new JTextField(10);
//         JLabel quantityLabel = new JLabel("Quantity:");
//         JTextField quantityField = new JTextField(10);
//         JButton addButton = new JButton("Add Product");
//         JButton updateButton = new JButton("Update Product");
//         JButton billButton = new JButton("Generate Bill");

//         addButton.setBackground(Color.BLACK);
//         updateButton.setBackground(Color.BLACK);
//         billButton.setBackground(Color.BLACK);
//         addButton.setForeground(Color.WHITE);
//         updateButton.setForeground(Color.WHITE);
//         billButton.setForeground(Color.WHITE);
//         addButton.setFocusPainted(false);
//         updateButton.setFocusPainted(false);
//         billButton.setFocusPainted(false);

//         inputPanel.add(nameLabel);
//         inputPanel.add(nameField);
//         inputPanel.add(priceLabel);
//         inputPanel.add(priceField);
//         inputPanel.add(quantityLabel);
//         inputPanel.add(quantityField);
//         inputPanel.add(addButton);
//         inputPanel.add(updateButton);
//         inputPanel.add(billButton);

//         String[] columnNames = {"Product Name", "Price", "Quantity"};
//         tableModel = new DefaultTableModel(columnNames, 0);
//         JTable table = new JTable(tableModel);
//         JScrollPane tableScrollPane = new JScrollPane(table);

//         addButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 String name = nameField.getText();
//                 double price = Double.parseDouble(priceField.getText());
//                 int quantity = Integer.parseInt(quantityField.getText());

//                 products.add(new Product(name, price, quantity));
//                 tableModel.addRow(new Object[]{name, price, quantity});

//                 nameField.setText("");
//                 priceField.setText("");
//                 quantityField.setText("");
//             }
//         });

//         updateButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 if (selectedRow >= 0) {
//                     String updatedName = nameField.getText();
//                     double updatedPrice = Double.parseDouble(priceField.getText());
//                     int updatedQuantity = Integer.parseInt(quantityField.getText());

//                     Product updatedProduct = products.get(selectedRow);
//                     updatedProduct.setName(updatedName);
//                     updatedProduct.setPrice(updatedPrice);
//                     updatedProduct.setQuantity(updatedQuantity);

//                     tableModel.setValueAt(updatedName, selectedRow, 0);
//                     tableModel.setValueAt(updatedPrice, selectedRow, 1);
//                     tableModel.setValueAt(updatedQuantity, selectedRow, 2);

//                     selectedRow = -1;
//                     nameField.setText("");
//                     priceField.setText("");
//                     quantityField.setText("");
//                 } else {
//                     JOptionPane.showMessageDialog(frame, "Please select a row to update!", "Error", JOptionPane.ERROR_MESSAGE);
//                 }
//             }
//         });

//         billButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 if (products.isEmpty()) {
//                     JOptionPane.showMessageDialog(frame, "No products added!", "Error", JOptionPane.ERROR_MESSAGE);
//                     return;
//                 }

//                 // Initialize total amount
//                 double totalAmount = 0;

//                 // Create a StringBuilder to store the bill details
//                 StringBuilder billDetails = new StringBuilder();
//                 billDetails.append("---------- Invoice ----------\n");

//                 // Loop through each product and calculate the total amount
//                 for (Product product : products) {
//                     double productTotal = product.getPrice() * product.getQuantity();
//                     totalAmount += productTotal;

//                     // Append product details to the bill
//                     billDetails.append(String.format("%s: %.2f x %d = %.2f\n", product.getName(), product.getPrice(), product.getQuantity(), productTotal));
//                 }

//                 // Append total amount to the bill
//                 billDetails.append("\nTotal Amount: ").append(String.format("%.2f", totalAmount));
//                 billDetails.append("\n-----------------------------");

//                 // Display the bill in a message dialog
//                 JOptionPane.showMessageDialog(frame, billDetails.toString(), "Generated Bill", JOptionPane.INFORMATION_MESSAGE);
//             }
//         });

//         table.getSelectionModel().addListSelectionListener(e -> {
//             if (!e.getValueIsAdjusting()) {
//                 selectedRow = table.getSelectedRow();
//                 if (selectedRow >= 0) {
//                     Product selectedProduct = products.get(selectedRow);
//                     nameField.setText(selectedProduct.getName());
//                     priceField.setText(String.valueOf(selectedProduct.getPrice()));
//                     quantityField.setText(String.valueOf(selectedProduct.getQuantity()));
//                 }
//             }
//         });

//         mainPanel.add(inputPanel, BorderLayout.NORTH);
//         mainPanel.add(tableScrollPane, BorderLayout.CENTER);

//         frame.add(mainPanel);
//         frame.setVisible(true);
//     }
// }


import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// import java.awt.desktop.Desktop;
import java.awt.event.ActionEvent;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;

class Product {
    String name;
    double price;
    int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

public class SupermarketSystem {
    private HashMap<String, String> users = new HashMap<>(); // Stores user credentials
    private ArrayList<Product> products = new ArrayList<>();
    private DefaultTableModel tableModel;
    private int selectedRow = -1;  // For tracking selected row for updating

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SupermarketSystem::new); // Ensure GUI creation is on the Event Dispatch Thread
    }

    public SupermarketSystem() {
        showLoginSignupScreen(); // Show login/signup before the supermarket system
    }

    // Method to show login/signup screen
    private void showLoginSignupScreen() {
        JFrame frame = new JFrame("Login / Signup");
        frame.setSize(450, 500);  // Set the size of the frame
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);  // Center the frame on the screen
        frame.getContentPane().setBackground(Color.decode("#F5F7FF"));

        JPanel mainPanel = new JPanel();
        mainPanel.setBorder(new EmptyBorder(30, 30, 30, 30));  // Padding around the main panel
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                new EmptyBorder(30, 40, 30, 40)
        ));

        JLabel logo = new JLabel("Invoicee", SwingConstants.CENTER);
        logo.setFont(new Font("Arial", Font.BOLD, 24));
        logo.setForeground(Color.decode("#3F51B5"));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(logo);

        JLabel loginTitle = new JLabel("Login", SwingConstants.CENTER);
        loginTitle.setFont(new Font("Arial", Font.BOLD, 18));
        loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginTitle.setBorder(new EmptyBorder(20, 0, 20, 0));
        mainPanel.add(loginTitle);

        JTextField userField = new JTextField(15);
        userField.setFont(new Font("Arial", Font.PLAIN, 14));
        userField.setBorder(BorderFactory.createTitledBorder("Email"));

        JPasswordField passField = new JPasswordField(15);
        passField.setFont(new Font("Arial", Font.PLAIN, 14));
        passField.setBorder(BorderFactory.createTitledBorder("Password"));

        JButton loginButton = new JButton("Login");
        styleButton(loginButton, "#3F51B5", "#FFFFFF");

        JButton signupButton = new JButton("Sign Up");
        styleButton(signupButton, "#FFFFFF", "#3F51B5");
        signupButton.setBorder(BorderFactory.createLineBorder(Color.decode("#3F51B5")));

        JCheckBox rememberMe = new JCheckBox("Remember Me");
        rememberMe.setBackground(Color.WHITE);
        rememberMe.setFont(new Font("Arial", Font.PLAIN, 12));

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(5, 1, 10, 10));  // Grid layout with 5 rows and spacing
        formPanel.setBackground(Color.WHITE);
        formPanel.add(userField);
        formPanel.add(passField);
        formPanel.add(rememberMe);
        formPanel.add(loginButton);
        formPanel.add(signupButton);

        mainPanel.add(formPanel);

        JLabel notRegistered = new JLabel("Not registered yet? Create an account", SwingConstants.CENTER);
        notRegistered.setFont(new Font("Arial", Font.PLAIN, 12));
        notRegistered.setBorder(new EmptyBorder(10, 0, 10, 0));
        notRegistered.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(notRegistered);

        frame.add(mainPanel);
        frame.setVisible(true);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText();
                String password = new String(passField.getPassword());

                if (validateLogin(username, password)) {
                    JOptionPane.showMessageDialog(frame, "Login successful", "Success", JOptionPane.INFORMATION_MESSAGE);
                    frame.dispose();  // Close login window
                    showSupermarketSystem(); // Open supermarket system
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        signupButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText();
                String password = new String(passField.getPassword());

                if (validateSignup(username, password)) {
                    users.put(username, password);  // Store new user
                    JOptionPane.showMessageDialog(frame, "Signup successful! Please login.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    frame.dispose();  // Close signup window
                    showLoginSignupScreen();  // Reopen login window
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid signup details!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private void styleButton(JButton button, String bgColor, String fgColor) {
        button.setBackground(Color.decode(bgColor));
        button.setForeground(Color.decode(fgColor));
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }

    private boolean validateLogin(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }
        return users.containsKey(username) && users.get(username).equals(password);
    }

    private boolean validateSignup(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }
        return !users.containsKey(username);
    }

    private void showSupermarketSystem() {
        JFrame frame = new JFrame("Supermarket Management System");
        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Product Information"));

        JLabel nameLabel = new JLabel("Product Name:");
        JTextField nameField = new JTextField(10);
        JLabel priceLabel = new JLabel("Price:");
        JTextField priceField = new JTextField(10);
        JLabel quantityLabel = new JLabel("Quantity:");
        JTextField quantityField = new JTextField(10);
        JButton addButton = new JButton("Add Product");
        JButton updateButton = new JButton("Update Product");
        JButton billButton = new JButton("Generate Bill");

        addButton.setBackground(Color.BLACK);
        updateButton.setBackground(Color.BLACK);
        billButton.setBackground(Color.BLACK);
        addButton.setForeground(Color.WHITE);
        updateButton.setForeground(Color.WHITE);
        billButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        updateButton.setFocusPainted(false);
        billButton.setFocusPainted(false);

        inputPanel.add(nameLabel);
        inputPanel.add(nameField);
        inputPanel.add(priceLabel);
        inputPanel.add(priceField);
        inputPanel.add(quantityLabel);
        inputPanel.add(quantityField);
        inputPanel.add(addButton);
        inputPanel.add(updateButton);
        inputPanel.add(billButton);

        String[] columnNames = {"Product Name", "Price", "Quantity"};
        tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(table);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());
                int quantity = Integer.parseInt(quantityField.getText());

                products.add(new Product(name, price, quantity));
                tableModel.addRow(new Object[]{name, price, quantity});

                nameField.setText("");
                priceField.setText("");
                quantityField.setText("");
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedRow >= 0) {
                    String updatedName = nameField.getText();
                    double updatedPrice = Double.parseDouble(priceField.getText());
                    int updatedQuantity = Integer.parseInt(quantityField.getText());

                    Product updatedProduct = products.get(selectedRow);
                    updatedProduct.setName(updatedName);
                    updatedProduct.setPrice(updatedPrice);
                    updatedProduct.setQuantity(updatedQuantity);

                    tableModel.setValueAt(updatedName, selectedRow, 0);
                    tableModel.setValueAt(updatedPrice, selectedRow, 1);
                    tableModel.setValueAt(updatedQuantity, selectedRow, 2);

                    selectedRow = -1;
                    nameField.setText("");
                    priceField.setText("");
                    quantityField.setText("");
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select a row to update!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        billButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (products.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "No products added!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Initialize total amount
                double totalAmount = 0;

                // Create a StringBuilder to store the bill details
                StringBuilder billDetails = new StringBuilder();
                billDetails.append("---------- Invoice ----------\n");

                // Loop through each product and calculate the total amount
                for (Product product : products) {
                    double productTotal = product.getPrice() * product.getQuantity();
                    totalAmount += productTotal;

                    // Append product details to the bill
                    billDetails.append(String.format("%s: %.2f x %d = %.2f\n", product.getName(), product.getPrice(), product.getQuantity(), productTotal));
                }

                // Append total amount to the bill
                billDetails.append("\nTotal Amount: ").append(String.format("%.2f", totalAmount));
                billDetails.append("\n-----------------------------");

                // Display the bill in a message dialog
                JOptionPane.showMessageDialog(frame, billDetails.toString(), "Generated Bill", JOptionPane.INFORMATION_MESSAGE);

                // Generate QR code
                generateQRCode(totalAmount);
            }
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    Product selectedProduct = products.get(selectedRow);
                    nameField.setText(selectedProduct.getName());
                    priceField.setText(String.valueOf(selectedProduct.getPrice()));
                    quantityField.setText(String.valueOf(selectedProduct.getQuantity()));
                }
            }
        });

        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private void generateQRCode(double amount) {
        try {
            // QR code generation URL with dynamic amount
            String link="https://kodepay.free.nf/app/pay/index.php?user=22andamount="+amount;
            String qrCodeUrl = "https://api.qrserver.com/v1/create-qr-code/?size=150x150&data="+link;
            Desktop.getDesktop().browse(new URI(qrCodeUrl));
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error generating QR code!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
