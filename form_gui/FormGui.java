package form_gui;

import javax.swing.*;
import java.awt.*;

public class FormGui {

        JFrame jFrame;
        JLabel jLabel;
        Font font;

        public FormGui(){

            jFrame = new JFrame("CheckBox Example");
            jFrame.setBounds(30,30,500,400);

            jLabel = new JLabel();
            jLabel.setText("Welcome to Binary Brains");
            jLabel.setForeground(Color.black);
            jLabel.setBounds(170,20,200,40);

            jLabel.setFont(font);
            jLabel.setForeground(Color.GREEN);
            

            JRadioButton r1=new JRadioButton("Red");
            JRadioButton r2=new JRadioButton("Blue");
            JRadioButton r3=new JRadioButton("Green");

            r1.setBounds(75,100,100,30);
            r2.setBounds(75,150,100,30);
            r3.setBounds(75,200,100,30);

            ButtonGroup bg=new ButtonGroup();
            bg.add(r1);
            bg.add(r2);
            bg.add(r3);
            jFrame.add(r1);
            jFrame.add(r2);
            jFrame.add(r3);
            jFrame.setSize(300,300);


            JCheckBox checkBox1 = new JCheckBox("Bold");
            checkBox1.setBounds(300,100, 100,50);
            JCheckBox checkBox2 = new JCheckBox("Italic");
            checkBox2.setBounds(300,150, 100,50);
            jFrame.add(checkBox1);
            jFrame.add(checkBox2);
            jFrame.setSize(600,400);

            jFrame.add(jLabel);

            jFrame.setLayout(null);
            jFrame.setVisible(true);

        }
}
