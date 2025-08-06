import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame {
    private JTextField principalField, rateField, timeField, resultField;
    private JButton calculateButton, clearButton;

    public Main() {
        setTitle("Simple Interest Calculator");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        // Labels and TextFields
        add(new JLabel("Principal (P):"));
        principalField = new JTextField();
        add(principalField);

        add(new JLabel("Rate of Interest (R%):"));
        rateField = new JTextField();
        add(rateField);

        add(new JLabel("Time (T in years):"));
        timeField = new JTextField();
        add(timeField);

        add(new JLabel("Simple Interest:"));
        resultField = new JTextField();
        resultField.setEditable(false); // Non-editable result field
        add(resultField);

        // Buttons
        calculateButton = new JButton("Calculate");
        clearButton = new JButton("Clear");

        add(calculateButton);
        add(clearButton);

        // Action Listener for Calculate Button
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double P = Double.parseDouble(principalField.getText());
                    double R = Double.parseDouble(rateField.getText());
                    double T = Double.parseDouble(timeField.getText());

                    // Calculate Simple Interest
                    double SI = (P * R * T) / 100;
                    resultField.setText(String.format("%.2f", SI)); // Show result with 2 decimal places
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action Listener for Clear Button
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                principalField.setText("");
                rateField.setText("");
                timeField.setText("");
                resultField.setText("");
            }
        });

        setLocationRelativeTo(null); // Center the window
        setVisible(true);
    }

    public static void main(String[] args) {
        new Main();
    }
}
