import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

public class as{

    // A simple user data store for demo purposes
    private HashMap<String, String> users = new HashMap<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(as::new);
    }

    public as() {
        showLoginSignupScreen();
    }

    private void showLoginSignupScreen() {
        // Create a frame for the UI
        JFrame frame = new JFrame("Login / Signup");
        frame.setSize(450, 500);  // Set the size of the frame
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);  // Center the frame on the screen
        frame.getContentPane().setBackground(Color.decode("#F5F7FF"));

        // Main panel to contain all the form components
        JPanel mainPanel = new JPanel();
        mainPanel.setBorder(new EmptyBorder(30, 30, 30, 30));  // Padding around the main panel
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
            new EmptyBorder(30, 40, 30, 40)
        ));

        // Create a logo label
        JLabel logo = new JLabel("Invoicee", SwingConstants.CENTER);
        logo.setFont(new Font("Arial", Font.BOLD, 24));
        logo.setForeground(Color.decode("#3F51B5"));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(logo);

        // Title for the login form
        JLabel loginTitle = new JLabel("Login", SwingConstants.CENTER);
        loginTitle.setFont(new Font("Arial", Font.BOLD, 18));
        loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginTitle.setBorder(new EmptyBorder(20, 0, 20, 0));
        mainPanel.add(loginTitle);

        // Username input field
        JTextField userField = new JTextField(15);
        userField.setFont(new Font("Arial", Font.PLAIN, 14));
        userField.setBorder(BorderFactory.createTitledBorder("Email"));

        // Password input field
        JPasswordField passField = new JPasswordField(15);
        passField.setFont(new Font("Arial", Font.PLAIN, 14));
        passField.setBorder(BorderFactory.createTitledBorder("Password"));

        // Login button
        JButton loginButton = new JButton("Login");
        styleButton(loginButton, "#3F51B5", "#FFFFFF");

        // Signup button
        JButton signupButton = new JButton("Sign Up");
        styleButton(signupButton, "#FFFFFF", "#3F51B5");
        signupButton.setBorder(BorderFactory.createLineBorder(Color.decode("#3F51B5")));

        // Checkbox for 'Remember Me'
        JCheckBox rememberMe = new JCheckBox("Remember Me");
        rememberMe.setBackground(Color.WHITE);
        rememberMe.setFont(new Font("Arial", Font.PLAIN, 12));

        // Panel to contain the form components
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(5, 1, 10, 10));  // Grid layout with 5 rows and spacing
        formPanel.setBackground(Color.WHITE);
        formPanel.add(userField);
        formPanel.add(passField);
        formPanel.add(rememberMe);
        formPanel.add(loginButton);
        formPanel.add(signupButton);

        mainPanel.add(formPanel);

        // Label for 'Not registered yet?'
        JLabel notRegistered = new JLabel("Not registered yet? Create an account", SwingConstants.CENTER);
        notRegistered.setFont(new Font("Arial", Font.PLAIN, 12));
        notRegistered.setBorder(new EmptyBorder(10, 0, 10, 0));
        notRegistered.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(notRegistered);

        // Add the main panel to the frame and display the frame
        frame.add(mainPanel);
        frame.setVisible(true);

        // Action listener for Login button
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText();
                String password = new String(passField.getPassword());

                if (validateLogin(username, password)) {
                    JOptionPane.showMessageDialog(frame, "Login successful", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action listener for Signup button
        signupButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText();
                String password = new String(passField.getPassword());

                if (validateSignup(username, password)) {
                    users.put(username, password);  // Store new user
                    JOptionPane.showMessageDialog(frame, "Signup successful! Please login.", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid signup details!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    // Method to validate login credentials
    private boolean validateLogin(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }

    // Method to validate signup details
    private boolean validateSignup(String username, String password) {
        return !username.isEmpty() && !password.isEmpty() && !users.containsKey(username);
    }

    // Method to style buttons with background and foreground colors
    private void styleButton(JButton button, String bgColor, String fgColor) {
        button.setBackground(Color.decode(bgColor));
        button.setForeground(Color.decode(fgColor));
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }
}
