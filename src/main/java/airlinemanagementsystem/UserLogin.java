package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UserLogin extends JFrame implements ActionListener {

    JButton submit, reset, close;
    JTextField userName;
    JPasswordField pass;

    public UserLogin() {

        setLayout(null);

        // Background Image 
        ImageIcon i1 = new ImageIcon("/Users/nikhilattri/NetBeansProjects/AirlineManagementSystem/src/main/java/airlinemanagementsystem/icons/login.jpg");
        Image i2 = i1.getImage().getScaledInstance(500, 320, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 500, 320);
        add(image);

      
        Font customFont = new Font("KATHEN", Font.BOLD, 16);

        // Username Label
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(30, 30, 120, 25);
        lblusername.setForeground(Color.WHITE);
        lblusername.setFont(customFont);
        image.add(lblusername);

        // Username Field
        userName = new JTextField();
        userName.setBounds(170, 30, 250, 25);
        userName.setFont(customFont);
        image.add(userName);

        // Password Label
        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(30, 80, 120, 25);
        lblpassword.setForeground(Color.WHITE);
        lblpassword.setFont(customFont);
        image.add(lblpassword);

        // Password Field
        pass = new JPasswordField();
        pass.setBounds(170, 80, 250, 25);
        pass.setFont(customFont);
        image.add(pass);

        // Reset Button
        reset = new JButton("Reset");
        reset.setBounds(80, 160, 140, 35);
        reset.setFont(customFont);
        reset.addActionListener(this);
        image.add(reset);

        // Submit Button
        submit = new JButton("Submit");
        submit.setBounds(270, 160, 140, 35);
        submit.setFont(customFont);
        submit.addActionListener(this);
        image.add(submit);

        // Close Button
        close = new JButton("Close");
        close.setBounds(170, 220, 140, 35);
        close.setFont(customFont);
        close.addActionListener(this);
        image.add(close);

        setSize(500, 320);   // slightly bigger
        setLocation(550, 220);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String username = userName.getText();
            String password = pass.getText();

            try {
                DB c = new DB();

                String query = "select * from login where username = '" + username + "' and password = '" + password + "'";

                ResultSet rs = c.s.executeQuery(query);

                if (rs.next()) {
                    new HomePage();
                    setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password");
                    setVisible(false);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == close) {
            setVisible(false);

        } else if (ae.getSource() == reset) {
            userName.setText("");
            pass.setText("");
        }
    }

    public static void main(String[] args) {
        new UserLogin();
    }
}
