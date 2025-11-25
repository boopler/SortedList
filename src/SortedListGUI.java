import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SortedListGUI extends JFrame {
    private SortedList sortedList;
    private JTextField inputField;
    private JTextArea displayArea;

    public SortedListGUI() {
        super("Sorted List (Binary Search)");

        sortedList = new SortedList();

        inputField = new JTextField(20);
        JButton addButton = new JButton("Add");
        JButton searchButton = new JButton("Search");

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Text:"));
        topPanel.add(inputField);
        topPanel.add(addButton);
        topPanel.add(searchButton);

        displayArea = new JTextArea(15, 30);
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addValue();
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchValue();
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null); // center on screen
        setVisible(true);
    }

    private void addValue() {
        String text = inputField.getText().trim();
        if (text.isEmpty()) {
            return;
        }

        sortedList.add(text);
        inputField.setText("");
        updateDisplay("Added: \"" + text + "\"");
    }

    private void searchValue() {
        String text = inputField.getText().trim();
        if (text.isEmpty()) {
            return;
        }

        int result = sortedList.binarySearch(text);
        String message;

        if (result >= 0) {
            message = "Search for \"" + text + "\"\n"
                    + "Found at index: " + result;
        } else {
            int insertionPoint = -result - 1;
            message = "Search for \"" + text + "\"\n"
                    + "Not found.\n"
                    + "It would be at index: " + insertionPoint;
        }

        updateDisplay(message);
    }

    private void updateDisplay(String message) {
        StringBuilder sb = new StringBuilder();

        sb.append(message).append("\n\n");
        sb.append("Current list (sorted):\n");
        sb.append(sortedList.toString());

        displayArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SortedListGUI();
            }
        });
    }
}
