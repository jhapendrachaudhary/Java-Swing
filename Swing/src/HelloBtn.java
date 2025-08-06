import javax.swing.*;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class HelloBtn {
    JFrame frame;
    JLabel label1, imgLabel;
    JButton btn1;
    JRadioButton rBtn1, rBtn2;
    ButtonGroup gender;
    JCheckBox cBox1,cBox2, cBox3, cBox4;
    JComboBox<String> comboBox;

    HelloBtn(){
        frame = new JFrame();
        frame.setLayout(null);
        frame.setTitle("Hello World");
        frame.setSize(500, 500);
        frame.setLocation(100,100);
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);


        label1 = new JLabel("Hello World");
        label1.setBounds(10,20, 200, 20);
        frame.add(label1);

        btn1 = new JButton("Say Hello");
        btn1.setBounds(10, 50, 100, 20);
        frame.add(btn1);

        rBtn1 = new JRadioButton("Male");
        rBtn1.setBounds(10, 80, 80, 25);
        frame.add(rBtn1);

        rBtn2 = new JRadioButton("Female");
        rBtn2.setBounds(100, 80, 80, 25);
        frame.add(rBtn2);

        gender = new ButtonGroup();
        gender.add(rBtn1);
        gender.add(rBtn2);

        cBox1 = new JCheckBox("Apple");
        cBox2= new JCheckBox("Mango");
        cBox3 = new JCheckBox("Orange");
        cBox4 = new JCheckBox("Banana");

        cBox1.setBounds(10, 100, 80, 25);
        cBox2.setBounds(100, 100, 80, 25);
        cBox3.setBounds(190, 100, 80, 25);
        cBox4.setBounds(280, 100, 80, 25);

        frame.add(cBox1);
        frame.add(cBox2);
        frame.add(cBox3);
        frame.add(cBox4);

        String[] value = {"A","B","C","D","E"};
        comboBox = new JComboBox<>(value);
        comboBox.setBounds(30,150, 80, 25);
        frame.add(comboBox);

        ImageIcon img = new ImageIcon("A:\\JAVA\\Swing\\src\\photo.jpg");
        imgLabel = new JLabel(img);
        imgLabel.setBounds(30,190, 100,100);
        frame.add(imgLabel);
        frame.setVisible(true);
    }
        public static void main(String[] args){
            new HelloBtn();
        }

}
