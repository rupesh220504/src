package copyClear;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CopyClear implements ActionListener {

    JFrame jFrame;
    JTextField jTextField1,jTextField2;
    JButton jButton1,jButton2;

    public CopyClear()
    {
        //region Frame
        jFrame = new JFrame();
        jFrame.setBounds(20,20,400,400);
        jFrame.setTitle("Copy & Clear");
        //endregion

        //region Textfield
        jTextField1 = new JTextField();
        jTextField1.setBounds(30,30,150,40);
        jTextField2 = new JTextField();
        jTextField2.setBounds(250,30,150,40);
        //endregion

        //region Button
        jButton1 = new JButton();
        jButton1.setText("Copy");
        jButton1.setBounds(55,100,100,30);
        jButton2 = new JButton();
        jButton2.setText("Clear");
        jButton2.setBounds(275,100,100,30);
        //endregion

        jFrame.add(jTextField1);
        jFrame.add(jTextField2);
        jFrame.add(jButton1);
        jButton1.addActionListener(this);
        jFrame.add(jButton2);
        jButton2.addActionListener(this);

        jFrame.setLayout(null);
        jFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if(e.getSource() == jButton1)
            {
               String text = jTextField1.getText();
               jTextField2.setText(text);
            }
            else if (e.getSource() == jButton2)
            {
                jTextField1.setText("");
                jTextField2.setText("");
            }
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }
}
