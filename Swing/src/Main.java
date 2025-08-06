import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main implements ActionListener {
    JFrame frame;
    JLabel label1,label2;
    JTextField textField1,textField2;
    JButton button1,button2;
    JTextArea result;
    public Main() {
        frame = new JFrame("Swing");
        frame.setSize(400,400);
        frame.setLayout(new FlowLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        label1 = new JLabel("Enter Number 1");
        label1.setBounds(50,50,100,20);
        frame.add(label1);
        label2 = new JLabel("Enter Number 2");
        button1.addActionListener(this);
        button2.addActionListener(this);


    }
    public static void main(String[] args) {
        new Main();

    }
    @Override
    public void actionPerformed(ActionEvent e) {
        int num1 = Integer.parseInt(textField1.getText());
        int num2 = Integer.parseInt(textField2.getText());
        if(e.getSource() == button1){
            int sum = num1 + num2;
            System.out.println(sum);
        }else{
            int sub = num1 - num2;
            System.out.println(sub);
        }
    }

}