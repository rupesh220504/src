package student_Database;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.sql.*;


public class Studentdb implements ActionListener {
    JFrame jFrame;
    JLabel jLabel1, jLabel2, jLabel3, jLabel4;
    JTextField jTextFieldRno, jTextFieldName, jTextFieldCourse, jTextFieldFees;
    JButton jButtonFirst, jButtonNext, jButtonPrev, jButtonLast, jButtonNew, jButtonInsert, jButtonUpdate, jButtonDelete;
    JTextField jTextFieldSearch;  // New search text field
    JButton jButtonSearch;         // New search button

    JLabel jLabelImage; // New JLabel to display image
    JButton jButtonBrowse; // New button to browse for image
    String image; // To store the image path
    Font font;

    Connection con;
    Statement stmt;
    ResultSet rs;

    public Studentdb() {

        //region Frame
        jFrame = new JFrame("Student Data");
        jFrame.setBounds(30, 30, 600, 600);
        font = new Font("Times New Roman", Font.ITALIC, 18);
        jFrame.getContentPane().setBackground(Color.PINK);
        jFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //endregion

        //region Label
        jLabel1 = new JLabel("Roll No:");
        jLabel1.setBounds(20, 20, 200, 40);
        jLabel1.setFont(font);
        jLabel2 = new JLabel("Name:");
        jLabel2.setBounds(20, 60, 200, 40);
        jLabel2.setFont(font);
        jLabel3 = new JLabel("Course:");
        jLabel3.setBounds(20, 100, 200, 40);
        jLabel3.setFont(font);
        jLabel4 = new JLabel("Fees:");
        jLabel4.setBounds(20, 140, 200, 40);
        jLabel4.setFont(font);
        //endregion

        //region Textfield
        jTextFieldRno = new JTextField();
        jTextFieldRno.setBounds(220, 20, 200, 40);
        jTextFieldRno.setFont(font);
        jTextFieldRno.setEditable(false);

        jTextFieldName = new JTextField();
        jTextFieldName.setBounds(220, 60, 200, 40);
        jTextFieldName.setFont(font);
        jTextFieldCourse = new JTextField();
        jTextFieldCourse.setBounds(220, 100, 200, 40);
        jTextFieldCourse.setFont(font);
        jTextFieldFees = new JTextField();
        jTextFieldFees.setBounds(220, 140, 200, 40);
        jTextFieldFees.setFont(font);
        //endregion

        //region Buttons
        jButtonFirst = new JButton("First");
        jButtonFirst.setBounds(20, 200, 100, 40);
        jButtonFirst.setFont(font);
        jButtonNext = new JButton("Next");
        jButtonNext.setBounds(120, 200, 100, 40);
        jButtonNext.setFont(font);
        jButtonPrev = new JButton("Previous");
        jButtonPrev.setBounds(220, 200, 100, 40);
        jButtonPrev.setFont(font);
        jButtonLast = new JButton("Last");
        jButtonLast.setBounds(320, 200, 100, 40);
        jButtonLast.setFont(font);
        jButtonNew = new JButton("New");
        jButtonNew.setBounds(20, 240, 100, 40);
        jButtonNew.setFont(font);
        jButtonInsert = new JButton("Insert");
        jButtonInsert.setBounds(120, 240, 100, 40);
        jButtonInsert.setFont(font);
        jButtonUpdate = new JButton("Update");
        jButtonUpdate.setBounds(220, 240, 100, 40);
        jButtonUpdate.setFont(font);
        jButtonDelete = new JButton("Delete");
        jButtonDelete.setBounds(320, 240, 100, 40);
        jButtonDelete.setFont(font);
        //endregion

        //region Search Field
        jTextFieldSearch = new JTextField();
        jTextFieldSearch.setBounds(20, 300, 200, 40);
        jTextFieldSearch.setFont(font);

        jButtonSearch = new JButton("Search");
        jButtonSearch.setBounds(240, 300, 100, 40);
        jButtonSearch.setFont(font);
        //endregion

        //region Image Components
        jLabelImage = new JLabel();
        jLabelImage.setBounds(450, 20, 200, 200); // Adjust size and position as needed
        jLabelImage.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        jLabelImage.setPreferredSize(new Dimension(200, 200));

        jButtonBrowse = new JButton("Browse");
        jButtonBrowse.setBounds(500, 230, 100, 40);
        jButtonBrowse.setFont(font);
        //endregion

        jFrame.add(jLabel1);
        jFrame.add(jLabel2);
        jFrame.add(jLabel3);
        jFrame.add(jLabel4);
        jFrame.add(jTextFieldRno);
        jFrame.add(jTextFieldName);
        jFrame.add(jTextFieldCourse);
        jFrame.add(jTextFieldFees);
        jFrame.add(jButtonFirst);
        jFrame.add(jButtonNext);
        jFrame.add(jButtonPrev);
        jFrame.add(jButtonLast);
        jFrame.add(jButtonNew);
        jFrame.add(jButtonInsert);
        jFrame.add(jButtonUpdate);
        jFrame.add(jButtonDelete);
        jFrame.add(jTextFieldSearch);
        jFrame.add(jButtonSearch);
        jFrame.add(jLabelImage);
        jFrame.add(jButtonBrowse);

        jFrame.setLayout(null);
        jFrame.setVisible(true);

        jButtonFirst.addActionListener(this);
        jButtonNext.addActionListener(this);
        jButtonPrev.addActionListener(this);
        jButtonLast.addActionListener(this);
        jButtonNew.addActionListener(this);
        jButtonInsert.addActionListener(this);
        jButtonDelete.addActionListener(this);
        jButtonUpdate.addActionListener(this);
        jButtonSearch.addActionListener(this);
        jButtonBrowse.addActionListener(this);

        connectToDB();

    }

    public void connectToDB() {
        try {
            //step1 : load driver class
            Class.forName("com.mysql.cj.jdbc.Driver");

            //Step2 : Establish connection
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb?useTimezone=true&serverTimezone=UTC",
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
                showData();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showData() {
        try {
            jTextFieldRno.setText(rs.getString(1));
            jTextFieldName.setText(rs.getString(2));
            jTextFieldCourse.setText(rs.getString(3));
            jTextFieldFees.setText(rs.getString(4));
            image = rs.getString(5); // Assume 5th column is imagePath
            updateImageLabel();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clearALL() {
        jTextFieldRno.setText("");
        jTextFieldFees.setText("");
        jTextFieldCourse.setText("");
        jTextFieldName.setText("");
        jTextFieldRno.setEditable(true);

    }

    public void insertData() {
        try {
            int rno = Integer.parseInt(jTextFieldRno.getText().trim());
            String name = jTextFieldName.getText().trim();
            String crs = jTextFieldCourse.getText().trim();
            float fee = Float.parseFloat(jTextFieldFees.getText().trim());

            if (name.isEmpty() || crs.isEmpty()) {
                JOptionPane.showMessageDialog(jFrame, "Name and Course cannot be empty!");
                return;
            }

            String qry = "INSERT INTO student VALUES (" + rno + ", '" + name + "', '" + crs + "', " + fee + ", '" + image + "');";

            System.out.println(qry);

            int n = stmt.executeUpdate(qry);
            if (n > 0) {
                JOptionPane.showMessageDialog(jFrame, "Data insertion success");
                clearALL();
                getData();
            }
            jTextFieldRno.setEditable(false);

        }catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(jFrame, "Error inserting data: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(jFrame, "Please enter valid numeric values for Roll No and Fees.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateData()
    {
        try
        {
            int rno = Integer.parseInt(jTextFieldRno.getText().trim());
            String name = jTextFieldName.getText().trim();
            String crs = jTextFieldCourse.getText().trim();
            float fee = Float.parseFloat(jTextFieldFees.getText().trim());

            if (name.isEmpty() || crs.isEmpty()) {
                JOptionPane.showMessageDialog(jFrame, "Name and Course cannot be empty!");
                return;
            }

            String qry = "update student set name = '" + name + "',course = '" + crs + "',fees = " + fee + " where rno = " + rno;


            System.out.println(qry);

            int n = stmt.executeUpdate(qry);
            if(n > 0) {
                JOptionPane.showMessageDialog(jFrame, "Data Updated success");
                getData();
            }else {
                JOptionPane.showMessageDialog(jFrame, "No record found with Roll No: " + rno);
            }
        }catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(jFrame, "Error updating data: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(jFrame, "Please enter valid numeric values for Roll No and Fees.");
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public void deleteData()
    {
        try
        {
            int rno = Integer.parseInt(jTextFieldRno.getText());

            String qry = "delete from student where rno = " + rno;

            //System.out.println(qry);

            int n = stmt.executeUpdate(qry);
            if(n > 0)
            {
                JOptionPane.showMessageDialog(jFrame,"data Deleted SuccessFully ");
                getData();
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public void searchData() {
        try {
            int rno = Integer.parseInt(jTextFieldSearch.getText());
            String qry = "SELECT * FROM student WHERE rno = " + rno;
            rs = stmt.executeQuery(qry);
            if (rs.next()) {
                showData(); // Show the found data
            } else {
                JOptionPane.showMessageDialog(jFrame, "No record found with Roll No: " + rno);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateImageLabel() {
        if (image != null && !image.isEmpty()) {
            ImageIcon icon = new ImageIcon(image);
            Image img = icon.getImage().getScaledInstance(jLabelImage.getWidth(), jLabelImage.getHeight(), Image.SCALE_SMOOTH);
            jLabelImage.setIcon(new ImageIcon(img));
        } else {
            jLabelImage.setIcon(null); // Clear the icon if no path is present
        }
    }

    public void browseImage() {
        JFileChooser fileChooser = new JFileChooser();
        int returnValue = fileChooser.showOpenDialog(null);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            image = selectedFile.getAbsolutePath(); // Store the selected file path
            updateImageLabel(); // Update image label to display the new image
        }
    }

    @Override
       public void actionPerformed(ActionEvent e) {
           try
           {
               if(e.getSource() == jButtonNext)
               {
                   if(rs.next() == true)
                       showData();
                   else
                       JOptionPane.showMessageDialog(jFrame,"Last Record ");

               }
               else if(e.getSource() == jButtonPrev)
               {
                   if(rs.previous() == true)
                       showData();
                   else
                       JOptionPane.showMessageDialog(jFrame,"First Record");
               }
               else if(e.getSource() == jButtonFirst)
               {
                   if(rs.first() == true)
                       showData();
               }
               else if(e.getSource() == jButtonLast)
               {
                   if(rs.last() == true)
                       showData();
               }
               else if(e.getSource() == jButtonNew)
                   clearALL();
               else if(e.getSource() == jButtonInsert)
                   insertData();
               else if(e.getSource() == jButtonDelete)
                   deleteData();
               else if(e.getSource() == jButtonUpdate)
                   updateData();
               else if (e.getSource() == jButtonSearch) {
                   searchData(); // Call search data method on button click
               }
               else if (e.getSource() == jButtonBrowse) {
                   browseImage(); // Call to browse image method
               }

           }
           catch (Exception ex)
           {
               ex.printStackTrace();
           }
       }
   }
