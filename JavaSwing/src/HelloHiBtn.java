import javax.swing.*;
import java.awt.*;

public class HelloHiBtn extends JFrame {
    private JTextField helloField,hiField;
    private JButton helloBtn,hiBtn;

    public HelloHiBtn() {

    setSize(350, 250);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new GridLayout(5, 2, 10, 10));
        helloField = new JTextField();
//        add(helloField);
        helloBtn = new JButton("Hello");
//        hiField = new JTextField();
//        add(hiField);
        hiBtn = new JButton("Hi");

        add(helloField);
        add(helloBtn);
        add(hiBtn);
        helloBtn.addActionListener(e -> {
            helloField.setText("Hello");
        });
        hiBtn.addActionListener(e -> {
            helloField.setText("Hi");
        });
        setLocationRelativeTo(null); // Center the window
        setVisible(true);
    }
    public static void main(String[] args) {
        new HelloHiBtn();
    }
}

