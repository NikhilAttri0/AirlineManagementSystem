package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CustomerDetails extends JFrame implements ActionListener {
    
    JTextField tfname, tfphone, tfaadhar, tfnationality, tfaddress;
    JRadioButton rbmale, rbfemale;

    public CustomerDetails() {

        setLayout(null);

        // Full Background Image
        ImageIcon i1 = new ImageIcon("/Users/nikhilattri/NetBeansProjects/AirlineManagementSystem/src/main/java/airlinemanagementsystem/icons/customerdetails.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 600, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel background = new JLabel(i3);
        background.setBounds(0, 0, 900, 600);
        add(background);

        JLabel heading = new JLabel("ADD CUSTOMER DETAILS");
        heading.setBounds(280, 20, 500, 35);
        heading.setFont(new Font("KATHEN", Font.PLAIN, 32));
        heading.setForeground(Color.WHITE);
        background.add(heading);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(60, 80, 150, 25);
        lblname.setFont(new Font("TIMES", Font.PLAIN, 16));
        lblname.setForeground(Color.WHITE);
        background.add(lblname);

        tfname = new JTextField();
        tfname.setBounds(220, 80, 150, 25);
        background.add(tfname);

        JLabel lblnationality = new JLabel("Nationality");
        lblnationality.setBounds(60, 130, 150, 25);
        lblnationality.setFont(new Font("TIMES", Font.PLAIN, 16));
        lblnationality.setForeground(Color.WHITE);
        background.add(lblnationality);

        tfnationality = new JTextField();
        tfnationality.setBounds(220, 130, 150, 25);
        background.add(tfnationality);

        JLabel lblaadhar = new JLabel("Aadhar Number");
        lblaadhar.setBounds(60, 180, 150, 25);
        lblaadhar.setFont(new Font("TIMES", Font.PLAIN, 16));
        lblaadhar.setForeground(Color.WHITE);
        background.add(lblaadhar);

        tfaadhar = new JTextField();
        tfaadhar.setBounds(220, 180, 150, 25);
        background.add(tfaadhar);

        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(60, 230, 150, 25);
        lbladdress.setFont(new Font("TIMES", Font.PLAIN, 16));
        lbladdress.setForeground(Color.WHITE);
        background.add(lbladdress);

        tfaddress = new JTextField();
        tfaddress.setBounds(220, 230, 150, 25);
        background.add(tfaddress);

        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(60, 280, 150, 25);
        lblgender.setFont(new Font("TIMES", Font.PLAIN, 16));
        lblgender.setForeground(Color.WHITE);
        background.add(lblgender);

        ButtonGroup gendergroup = new ButtonGroup();

        rbmale = new JRadioButton("Male");
        rbmale.setBounds(220, 280, 70, 25);
        rbmale.setOpaque(false);
        rbmale.setForeground(Color.WHITE);
        background.add(rbmale);

        rbfemale = new JRadioButton("Female");
        rbfemale.setBounds(300, 280, 80, 25);
        rbfemale.setOpaque(false);
        rbfemale.setForeground(Color.WHITE);
        background.add(rbfemale);

        gendergroup.add(rbmale);
        gendergroup.add(rbfemale);

        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(60, 330, 150, 25);
        lblphone.setFont(new Font("TIMES", Font.PLAIN, 16));
        lblphone.setForeground(Color.WHITE);
        background.add(lblphone);

        tfphone = new JTextField();
        tfphone.setBounds(220, 330, 150, 25);
        background.add(tfphone);

        JButton save = new JButton("SAVE");
        save.setFont(new Font("KATHEN", Font.BOLD, 16));
        save.setBackground(Color.black);
        save.setForeground(Color.black);
        save.setBounds(210, 380, 170, 50);
        save.addActionListener(this);
        background.add(save);

        setSize(900, 600);
        setLocation(300, 150);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String name = tfname.getText();
        String nationality = tfnationality.getText();
        String phone = tfphone.getText();
        String address = tfaddress.getText();
        String aadhar = tfaadhar.getText();

        String gender = null;

        if (rbmale.isSelected()) {
            gender = "Male";
        } else {
            gender = "Female";
        }

        try {
            DB conn = new DB();

            String query = "insert into passenger values('" + name + "', '" + nationality + "', '" + phone + "', '" + address + "', '" + aadhar + "', '" + gender + "')";

            conn.s.executeUpdate(query);

            JOptionPane.showMessageDialog(null, "Customer Details Added Successfully");

            setVisible(false);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new CustomerDetails();
    }
}