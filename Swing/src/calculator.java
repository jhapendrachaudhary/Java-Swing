import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class calculator extends JFrame implements ActionListener {
    private JTextField t1, t2, result;
    private JButton add, subtract, multiply, divide;

    public calculator() {
        setTitle("Simple Calculator");
        setSize(300, 250);
        setLocation(100, 100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel l1 = new JLabel("First Number:");
        l1.setBounds(10, 20, 100, 25);
        add(l1);

        t1 = new JTextField();
        t1.setBounds(120, 20, 150, 25);
        add(t1);

        JLabel l2 = new JLabel("Second Number:");
        l2.setBounds(10, 60, 100, 25);
        add(l2);

        t2 = new JTextField();
        t2.setBounds(120, 60, 150, 25);
        add(t2);

        // Buttons
        add = new JButton("Add");
        add.setBounds(10, 100, 80, 30);
        add.addActionListener(this);
        add(add);

        subtract = new JButton("Subtract");
        subtract.setBounds(100, 100, 100, 30);
        subtract.addActionListener(this);
        add(subtract);

        multiply = new JButton("Multiply");
        multiply.setBounds(10, 140, 90, 30);
        multiply.addActionListener(this);
        add(multiply);

        divide = new JButton("Divide");
        divide.setBounds(110, 140, 90, 30);
        divide.addActionListener(this);
        add(divide);

        // Result Field
        result = new JTextField();
        result.setBounds(10, 180, 260, 30);
        result.setEditable(false);
        add(result);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double num1 = Double.parseDouble(t1.getText());
            double num2 = Double.parseDouble(t2.getText());
            double res = 0;

            if (e.getSource() == add) {
                res = num1 + num2;
            } else if (e.getSource() == subtract) {
                res = num1 - num2;
            } else if (e.getSource() == multiply) {
                res = num1 * num2;
            } else if (e.getSource() == divide) {
                if (num2 == 0) {
                    result.setText("Error: Division by zero");
                    return;
                }
                res = num1 / num2;
            }

            result.setText("Result: " + res);
        } catch (NumberFormatException ex) {
            result.setText("Please enter valid numbers.");
        }
    }

    public static void main(String[] args) {
        new calculator();
    }
}
