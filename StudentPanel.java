import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentPanel extends JFrame implements ActionListener {

    JTextField itemNameField, dateField, locationField;
    JTextArea descriptionArea;
    JButton submitBtn;

    public StudentPanel() {
        setTitle("Report Lost/Found Item");
        setSize(400, 400);
        setLayout(new GridLayout(5, 2));

        JLabel itemLabel = new JLabel("Item Name:");
        JLabel descLabel = new JLabel("Description:");
        JLabel dateLabel = new JLabel("Date:");
        JLabel locationLabel = new JLabel("Location:");

        itemNameField = new JTextField();
        descriptionArea = new JTextArea();
        dateField = new JTextField();
        locationField = new JTextField();

        submitBtn = new JButton("Submit");
        submitBtn.addActionListener(this);

        add(itemLabel);
        add(itemNameField);
        add(descLabel);
        add(new JScrollPane(descriptionArea));
        add(dateLabel);
        add(dateField);
        add(locationLabel);
        add(locationField);
        add(new JLabel(""));
        add(submitBtn);

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        String item = itemNameField.getText();
        String desc = descriptionArea.getText();
        String date = dateField.getText();
        String location = locationField.getText();

        // ✅ Input Validation
        if (item.isEmpty() || desc.isEmpty() || date.isEmpty() || location.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }

        // ✅ Success Message
        JOptionPane.showMessageDialog(this, "Item Report Submitted Successfully!");

        // Clear fields
        itemNameField.setText("");
        descriptionArea.setText("");
        dateField.setText("");
        locationField.setText("");
    }
}