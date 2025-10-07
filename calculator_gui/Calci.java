package calculator_gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calci implements ActionListener {

    JFrame jFrame;
    JLabel jLabel;
    JTextField jTextField1,jTextField2,jTextField3;
    JButton jButton1,jButton2,jButton3,jButton4,jButton5,jButton6,jButton7;
    Font font;

    public Calci()
    {
        //region Frame
        jFrame = new JFrame();
        jFrame.setBounds(30,30,400,400);
        jFrame.setTitle("Calculator");

        font = new Font("Arial",Font.BOLD,18);
        jLabel = new JLabel(" =");
        jLabel.setBounds(240,20,30,30);
        //endregion

        jFrame.add(jLabel);

        //region Textfield
        jTextField1 = new JTextField();
        jTextField1.setBounds(20,20,100,30);
        jTextField1.setFont(font);
        jTextField2 = new JTextField();
        jTextField2.setBounds(140,20,100,30);
        jTextField2.setFont(font);
        jTextField3 = new JTextField();
        jTextField3.setBounds(260,20,100,30);
        jTextField3.setFont(font);
        //endregion

        //region Buttons
        jButton1 = new JButton();
        jButton1.setText("+");
        jButton1.setBounds(20,70,80,30);

        jButton2 = new JButton();
        jButton2.setText("-");
        jButton2.setBounds(150,70,80,30);

        jButton3 = new JButton();
        jButton3.setText("*");
        jButton3.setBounds(280,70,80,30);

        jButton4 = new JButton();
        jButton4.setText("%");
        jButton4.setBounds(20,120,80,30);

        jButton5 = new JButton();
        jButton5.setText("/");
        jButton5.setBounds(150,120,80,30);

        jButton6 = new JButton();
        jButton6.setText("√");
        jButton6.setBounds(280,120,80,30);

        jButton7 = new JButton();
        jButton7.setText("Clear");
        jButton7.setBounds(120,220,120,30);
        //endregion

        jFrame.add(jTextField1);
        jFrame.add(jTextField2);
        jFrame.add(jTextField3);
        jFrame.add(jButton1);
        jButton1.addActionListener(this);
        jFrame.add(jButton2);
        jButton2.addActionListener(this);
        jFrame.add(jButton3);
        jButton3.addActionListener(this);
        jFrame.add(jButton4);
        jButton4.addActionListener(this);
        jFrame.add(jButton5);
        jButton5.addActionListener(this);
        jFrame.add(jButton6);
        jButton6.addActionListener(this);
        jFrame.add(jButton7);
        jButton7.addActionListener(this);

        jFrame.setLayout(null);
        jFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == jButton1) {
                int num1 = Integer.parseInt(jTextField1.getText());
                int num2 = Integer.parseInt(jTextField2.getText());
                jTextField3.setText(String.valueOf(num1 + num2));
            } else if (e.getSource() == jButton2) {
                String text1 = jTextField1.getText();
                String text2 = jTextField2.getText();
                int num1 = Integer.parseInt(text1);
                int num2 = Integer.parseInt(text2);

                int sum = num1 - num2;
                jTextField3.setText(String.valueOf(sum));
            }
            else if (e.getSource() == jButton3) {
                String text1 = jTextField1.getText();
                String text2 = jTextField2.getText();
                int num1 = Integer.parseInt(text1);
                int num2 = Integer.parseInt(text2);

                int sum = num1 * num2;
                jTextField3.setText(String.valueOf(sum));
            }
            else if(e.getSource() == jButton4) {
                String text1 = jTextField1.getText();
                String text2 = jTextField2.getText();
                int num1 = Integer.parseInt(text1);
                int num2 = Integer.parseInt(text2);

                int sum = num1 % num2;
                jTextField3.setText(String.valueOf(sum));
            }
            else if(e.getSource() == jButton5) {
                int num1 = Integer.parseInt(jTextField1.getText());
                int num2 = Integer.parseInt(jTextField2.getText());

                if(num2 == 0){
                    jTextField3.setText("Cant Divide by Zero");
                }else{
                    jTextField3.setText(String.valueOf(num1/num2));
                }
            }
            else if (e.getSource() == jButton6) {
                double num1 = Double.parseDouble(jTextField1.getText());
                if(num1 < 0){
                    jTextField3.setText("Invalid Input");
                }
                else{
                    jTextField3.setText(String.valueOf(Math.sqrt(num1)));
                }
            } else if (e.getSource() == jButton7) {
                jTextField1.setText("");
                jTextField2.setText("");
                jTextField3.setText("");
            }
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
        }
}
