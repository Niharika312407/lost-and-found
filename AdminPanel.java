import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;

public class AdminPanel extends JFrame {

    JTable table;
    DefaultTableModel model;

    public AdminPanel() {
        setTitle("Admin Panel - Manage Items");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Columns
        String[] columns = {"Item Name", "Description", "Date", "Location"};

        // Table Model
        model = new DefaultTableModel(columns, 0);

        // Dummy Data (temporary)
        model.addRow(new Object[]{"Wallet", "Black leather wallet", "12-03-2026", "Library"});
        model.addRow(new Object[]{"Phone", "Samsung phone", "10-03-2026", "Cafeteria"});

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        // Buttons
        JButton deleteBtn = new JButton("Delete Selected");
        JButton clearBtn = new JButton("Clear All");

        // Delete selected row
        deleteBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                model.removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(this, "Select a row first!");
            }
        });

        // Clear all data
        clearBtn.addActionListener(e -> {
            model.setRowCount(0);
        });

        JPanel btnPanel = new JPanel();
        btnPanel.add(deleteBtn);
        btnPanel.add(clearBtn);

        add(scrollPane, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        new AdminPanel();
    }
}