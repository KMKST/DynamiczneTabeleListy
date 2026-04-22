import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TaskManagerApp extends JFrame {

    private JPanel mainPanel;
    private JTextField taskInput;
    private JButton addButton;
    private JList<String> taskList;
    private JButton deleteButton;
    private JLabel counterLabel;

    private DefaultListModel<String> listModel;

    public TaskManagerApp() {
        setContentPane(mainPanel);
        setTitle("Menedżer Zadań");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 380);
        setLocationRelativeTo(null);


        listModel = new DefaultListModel<>();
        taskList.setModel(listModel);

        updateCounter();


        addButton.addActionListener(e -> addTask());
        taskInput.addActionListener(e -> addTask());


        deleteButton.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index == -1) {
                JOptionPane.showMessageDialog(this,
                        "Zaznacz zadanie, które chcesz usunąć.",
                        "Brak zaznaczenia",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            listModel.remove(index);
            updateCounter();
        });


        taskList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = taskList.locationToIndex(e.getPoint());
                    if (index != -1) {
                        listModel.remove(index);
                        updateCounter();
                    }
                }
            }
        });

        setVisible(true);
    }


    private void addTask() {
        String text = taskInput.getText().trim();

        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Treść zadania nie może być pusta!",
                    "Błąd walidacji",
                    JOptionPane.ERROR_MESSAGE);
            taskInput.requestFocus();
            return;
        }

        listModel.addElement(text);
        taskInput.setText("");
        taskInput.requestFocus();
        updateCounter();
    }


    private void updateCounter() {
        counterLabel.setText("Liczba zadań: " + listModel.getSize());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TaskManagerApp::new);
    }
}