package Dhobi;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Dhobi implements ActionListener {

    JFrame jFrame;
    JLabel jLabelName,jLabelPass;
    JTextField jTextFieldName,jTextFieldPass;
    JButton jButtonLogin,jButtonNew;

    Connection con;
    Statement stmt;
    ResultSet rs;

    public Dhobi()
    {
        jFrame = new JFrame();
        jFrame.setBounds(20,20,600,600);
        jFrame.setTitle("Dhobi");

        jLabelName = new JLabel("Name:");
        jLabelName.setBounds(20,20,200,40);
        jLabelPass = new JLabel("Pass:");
        jLabelPass.setBounds(20,60,200,40);

        jTextFieldName = new JTextField();
        jTextFieldName.setBounds(220,20,200,40);
        jTextFieldPass = new JTextField();
        jTextFieldPass.setBounds(220,60,200,40);

        jButtonLogin = new JButton("Login");
        jButtonLogin.setBounds(40,110,150,40);
        jButtonNew = new JButton("New User");
        jButtonNew.setBounds(200,110,150,40);


        jFrame.add(jLabelName);
        jFrame.add(jLabelPass);
        jFrame.add(jTextFieldName);
        jFrame.add(jTextFieldPass);
        jFrame.add(jButtonLogin);
        jFrame.add(jButtonNew);


        jFrame.setLayout(null);
        jFrame.setVisible(true);
    }
    public void connectToDB() {
        try {
            //step1 : load driver class
            Class.forName("com.mysql.cj.jdbc.Driver");

            //Step2 : Establish connection
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb?useTimezone=true&serverTimezone=UTC",
                    "root", "Rupesh@123");

            getData();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getData() {
        try {
            //step 3: create statement object
            stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);

            //step 4: execute sql query and capture result
            rs = stmt.executeQuery("select * from student ");
            if (rs.next() == true) {

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if(e.getSource() == jButtonNew);
            showNewFrame();

        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }

    private void showNewFrame(){
        JFrame jFrame1 = new JFrame();
        jFrame.setBounds(20,20,500,500);


        JLabel jLabelName = new JLabel("Name:");
        jLabelName.setBounds(20,20,200,40);
        JLabel jLabelPass = new JLabel("Pass:");
        jLabelPass.setBounds(20,60,200,40);

        JTextField jTextFieldName = new JTextField();
        jTextFieldName.setBounds(220,20,200,40);
        JTextField jTextFieldPass = new JTextField();
        jTextFieldPass.setBounds(220,60,200,40);

        JButton jButtonLogin = new JButton("Login");
        jButtonLogin.setBounds(40,110,150,40);
        JButton jButtonNew = new JButton("New User");
        jButtonNew.setBounds(200,110,150,40);


        jFrame1.add(jLabelName);
        jFrame1.add(jLabelPass);
        jFrame1.add(jTextFieldName);
        jFrame1.add(jTextFieldPass);
        jFrame1.add(jButtonLogin);
        jFrame1.add(jButtonNew);


        jFrame1.setLocationRelativeTo(null);
        jFrame1.setVisible(true);
    }


}
