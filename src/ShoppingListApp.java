import javax.swing.*;
import java.awt.*;

public class ShoppingListApp extends JFrame {

    private JTextField itemInput;
    private JButton addButton;
    private JList<String> itemsList;
    private JButton deleteButton;
    private JPanel mainPanel; // panel główny z .form

    private DefaultListModel<String> listModel;

    public ShoppingListApp() {
        setContentPane(mainPanel);
        setTitle("Lista zakupów");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 520);
        setLocationRelativeTo(null);


        listModel = new DefaultListModel<>();
        itemsList.setModel(listModel);

        addButton.addActionListener(e -> addItem());
        itemInput.addActionListener(e -> addItem());


        deleteButton.addActionListener(e -> {
            int selectedIndex = itemsList.getSelectedIndex();
            if (selectedIndex == -1) {
                JOptionPane.showMessageDialog(this,
                        "Zaznacz produkt do usunięcia.",
                        "Brak zaznaczenia",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            listModel.remove(selectedIndex);
        });

        setVisible(true);
    }

    private void addItem() {
        String text = itemInput.getText().trim();
        if (text.isEmpty()) return;
        listModel.addElement(text);
        itemInput.setText("");
        itemInput.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ShoppingListApp::new);
    }
}