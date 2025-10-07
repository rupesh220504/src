package banner_gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Banner implements ActionListener {

    JFrame jFrame;
    JLabel jLabel;
    JRadioButton jRadioButton1,jRadioButton2,jRadioButton3;
    JCheckBox jCheckBox1,jCheckBox2;
    JButton jButton;
    Font font;

    public Banner(){

        //region Frame
        jFrame = new JFrame();
        jFrame.setBounds(20,20,400,400);
        jFrame.setTitle("Banner");
        //endregion

        //region Label
        font = new Font("Arial",Font.BOLD,18);
        jLabel= new JLabel("Welcome to Binary Brains");
        jLabel.setBounds(50,10,400,100);
        jLabel.setFont(font);
        //endregion

        //region RadioButtons
        jRadioButton1 =new JRadioButton("Red");
        jRadioButton1.setFont(font);
        jRadioButton2 =new JRadioButton("Blue");
        jRadioButton2.setFont(font);
        jRadioButton3 =new JRadioButton("Green");
        jRadioButton3.setFont(font);
        jRadioButton1.setBounds(40,100,70,40);
        jRadioButton2.setBounds(40,150,70,40);
        jRadioButton3.setBounds(40,200,100,40);
        ButtonGroup bg=new ButtonGroup();
        bg.add(jRadioButton1);
        bg.add(jRadioButton2);
        bg.add(jRadioButton3);
        jRadioButton1.addActionListener(this);
        jRadioButton2.addActionListener(this);
        jRadioButton3.addActionListener(this);
        jFrame.setSize(400,500);
        //endregion

        //region CheckBoxes
        jCheckBox1 = new JCheckBox("Bold");
        jCheckBox1.setFont(font);
        jCheckBox2 = new JCheckBox("Italic");
        jCheckBox2.setFont(font);
        jCheckBox1.setBounds(170,100, 70,40);
        jCheckBox2.setBounds(170,150, 70,40);
        jCheckBox1.addActionListener(this);
        jCheckBox2.addActionListener(this);
        jFrame.setSize(300,300);
        //endregion

        //region Botton
        jButton = new JButton("OK");
        jButton.setFont(font);
        jButton.setBounds(100,300,70,40);
        //endregion

        jFrame.add(jRadioButton1);
        jFrame.add(jRadioButton2);
        jFrame.add(jRadioButton3);
        jFrame.add(jCheckBox1);
        jFrame.add(jCheckBox2);
        jFrame.add(jButton);
        jFrame.add(jLabel);

        jFrame.setLayout(null);
        jFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == jRadioButton1) {
                jLabel.setForeground(Color.RED);
            } else if (e.getSource() == jRadioButton2) {
                jLabel.setForeground(Color.BLUE);
            } else if (e.getSource() == jRadioButton3) {
                jLabel.setForeground(Color.GREEN);
            }

            int style = Font.PLAIN;
            if (jCheckBox1.isSelected() && jCheckBox2.isSelected()) {
                style = Font.BOLD | Font.ITALIC;
            } else if (jCheckBox1.isSelected()) {
                style = Font.BOLD;
            } else if (jCheckBox2.isSelected()) {
                style = Font.ITALIC;
            }
            jLabel.setFont(new Font("Arial Black", style, 18));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}

