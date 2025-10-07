package registration_form_gui;

import javax.swing.*;
import java.awt.*;

//region registrationform
public class RegistrationForm {

    JFrame jFrame;
    Font font;
    public RegistrationForm()
    {
        //region frame
        jFrame = new JFrame();
        jFrame.setTitle("Registration Form");
        jFrame.setBounds(30,500,500,900);
        font = new Font("Times New Roman",Font.BOLD,14);
        jFrame.getContentPane().setBackground(Color.PINK);

        //region label
        JLabel jLabel1 = new JLabel("Name:");
        jLabel1.setFont(font);
        JLabel jLabel2 = new JLabel("Moblile No:");
        jLabel2.setFont(font);
        JLabel jLabel3 = new JLabel("College Name:");
        jLabel3.setFont(font);
        JLabel jLabel4 = new JLabel("Department Name:");
        jLabel4.setFont(font);
        JLabel jLabel5 = new JLabel("Gender:");
        jLabel5.setFont(font);
        JLabel jLabel6 = new JLabel("Language Known:");
        jLabel6.setFont(font);
        jLabel1.setBounds(20,20,150,40);
        jLabel2.setBounds(20,80,150,40);
        jLabel3.setBounds(20,140,150,40);
        jLabel4.setBounds(20,200,150,40);
        jLabel5.setBounds(20,260,150,40);
        jLabel6.setBounds(20,320,150,40);
        //endregion

        //region textfield
        JTextField jTextField1 = new JTextField();
        jTextField1.setFont(font);
        JTextField jTextField2 = new JTextField();
        jTextField2.setFont(font);
        jTextField1.setBounds(170,20,150,40);
        jTextField2.setBounds(170,80,150,40);
        //endregion

        //region textarea
        JTextArea jTextArea = new JTextArea();
        jTextArea.setBounds(170,140, 150,40);
        jTextArea.setFont(font);
        jTextArea.setLineWrap(true);
        jTextArea.setWrapStyleWord(true);
        jTextArea.setForeground(Color.BLACK);

        JScrollPane jScrollPane = new JScrollPane(jTextArea);
        jScrollPane.setBounds(170,140, 150,40);
        jScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        //endregion

        //region combobox
        jFrame = new JFrame();
        String department[]={"CSE","IT","CT","AIDS","ROBO & AI","INDUSTRIAL IOT","MECHANICAL","CIVIL","ETC","ECE","AERONAUTICAL","ELECTRICAL","ELOECTRONIC & POWER","CHEMICAL","BIOTECHNOLOGY",};
        JComboBox cb = new JComboBox(department);
        cb.setBounds(170, 200,150,40);
        cb.setFont(font);
        jFrame.add(cb);
        //endregion

        //region radiobutton
        JRadioButton r1=new JRadioButton("Male");
        r1.setFont(font);
        JRadioButton r2=new JRadioButton("Female");
        r2.setFont(font);
        r1.setBounds(170,260,70,40);
        r2.setBounds(300,260,70,40);
        ButtonGroup bg=new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        jFrame.add(r1);
        jFrame.add(r2);
        jFrame.setSize(800,300);
        //endregion

        //region checkbox
        JCheckBox checkBox1 = new JCheckBox("C");
        checkBox1.setFont(font);
        JCheckBox checkBox2 = new JCheckBox("C++");
        checkBox2.setFont(font);
        JCheckBox checkBox3 = new JCheckBox("Java");
        checkBox3.setFont(font);
        JCheckBox checkBox4 = new JCheckBox("Python");
        checkBox4.setFont(font);
        JCheckBox checkBox5 = new JCheckBox("PHP");
        checkBox5.setFont(font);
        JCheckBox checkBox6 = new JCheckBox("JS");
        checkBox6.setFont(font);
        checkBox1.setBounds(170,320, 70,40);
        checkBox2.setBounds(250,320, 70,40);
        checkBox3.setBounds(330,320, 70,40);
        checkBox4.setBounds(170,350, 70,40);
        checkBox5.setBounds(250,350, 70,40);
        checkBox6.setBounds(330,350, 70,40);
        jFrame.add(checkBox1);
        jFrame.add(checkBox2);
        jFrame.add(checkBox3);
        jFrame.add(checkBox4);
        jFrame.add(checkBox5);
        jFrame.add(checkBox6);
        jFrame.setSize(600,400);
        //endregion

        //region image&button
        JLabel imageLabel = new JLabel();
        imageLabel.setBounds(400,20,180,180);
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        JButton jButtonUpload = new JButton("Upload Image");
        jButtonUpload.setFont(font);
        jButtonUpload.setBounds(400,220,180,40);
        //endregion

        //region submibutton
        JButton jButton = new JButton("Submit");
        jButton.setFont(font);
        jButton.setBounds(200,450,100,40);
        //endregion

        jFrame.add(jLabel1);
        jFrame.add(jLabel2);
        jFrame.add(jTextField1);
        jFrame.add(jTextField2);
        jFrame.add(jScrollPane);
        jFrame.add(jLabel3);
        jFrame.add(jLabel4);
        jFrame.add(jLabel5);
        jFrame.add(jLabel6);
        jFrame.add(imageLabel);
        jFrame.add(jButtonUpload);
        jFrame.add(jButton);

        jFrame.setLayout(null);
        jFrame.setVisible(true);
        //endregion
    }
    //endregion
}

