import javax.swing.*;
import java.awt.*;

public class FeedPanel extends JFrame {

    JTextArea displayArea;

    public FeedPanel() {
        setTitle("Student Feed Panel - View Items");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        displayArea = new JTextArea();
        displayArea.setEditable(false);

        // Dummy Data (temporary)
        displayArea.append("Item: Wallet\n");
        displayArea.append("Description: Black leather wallet\n");
        displayArea.append("Date: 12-03-2026\n");
        displayArea.append("Location: Library\n\n");

        displayArea.append("Item: Phone\n");
        displayArea.append("Description: Samsung phone\n");
        displayArea.append("Date: 10-03-2026\n");
        displayArea.append("Location: Cafeteria\n");

        JScrollPane scrollPane = new JScrollPane(displayArea);

        add(scrollPane);

        setVisible(true);
    }

    public static void main(String[] args) {
        new FeedPanel();
    }
}