import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame implements ActionListener {

    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginBtn;

    public LoginFrame() {
        setTitle("Login - Lost & Found");
        setSize(300, 200);
        setLayout(new GridLayout(3, 2));

        JLabel userLabel = new JLabel("Username:");
        JLabel passLabel = new JLabel("Password:");

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        loginBtn = new JButton("Login");
        loginBtn.addActionListener(this);

        add(userLabel);
        add(usernameField);
        add(passLabel);
        add(passwordField);
        add(new JLabel(""));
        add(loginBtn);

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        // ✅ Input Validation
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fields cannot be empty!");
            return;
        }

        // ✅ Dummy Authentication
        if (username.equals("student") && password.equals("1234")) {
            JOptionPane.showMessageDialog(this, "Login Successful!");
            dispose(); // close login window
            new StudentPanel();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Credentials!");
        }
    }
}