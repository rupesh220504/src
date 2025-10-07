package pack_Gui;

import javax.swing.*;
import java.awt.*;


//region gui class
public class FirstGui {

    JFrame jFrame;
    JLabel jLabel;
    JTextField jTextField;
    Font font;
    ImageIcon imageIcon;
    JButton jButton = new JButton();

    public FirstGui()
    {
        //region frame
        jFrame = new JFrame();

        jFrame.setBounds(30,30,500,400);
        jFrame.setTitle("Rupesh Rahangdale");
        jFrame.getContentPane().setBackground(Color.RED);
        jFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //endregion

        imageIcon = new ImageIcon("C:\\Users\\VICTUS\\IdeaProjects\\Java\\src\\pack_Gui\\Aha-Soft-Large-User-Coffee-break.512.png");
        ImageIcon img = new ImageIcon();
        jFrame.setIconImage(imageIcon.getImage());

        font = new Font("Arial",Font.ITALIC,18);

        //region label
        jLabel = new JLabel();
        jLabel.setText("Enter Name:");
        jLabel.setFont(font);
        jLabel.setBounds(20,20,150,40);
        jLabel.setForeground(Color.BLUE);
        JLabel button = new JLabel("OK");
        button.setBounds(20,80,100,40);
        button.setBackground(Color.GREEN);
        jFrame.add(button);
        //endregion

        jTextField = new JTextField();
        jTextField.setBounds(170,20,200,40);
        jTextField.setFont(font);
        jTextField.setForeground(Color.RED);

        jFrame.add(jButton);
        jFrame.add(jLabel);
        jFrame.add(jTextField);

        jFrame.setLayout(null);
        jFrame.setVisible(true);
    }
    //endregion
}
