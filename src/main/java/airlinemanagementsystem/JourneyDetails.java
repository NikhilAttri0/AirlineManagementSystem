package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class JourneyDetails extends JFrame implements ActionListener {
    
    JTextField pnr;
    JButton show;
    
    JLabel lpnr, lticket, laadhar, lname, lnat, lfname, lfcode, lsrc, ldes, ldate;
    
    public JourneyDetails() {
        
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel heading = new JLabel("Journey Details");
        heading.setBounds(300, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 22));
        add(heading);

        pnr = new JTextField();
        pnr.setBounds(150, 80, 200, 30);
        pnr.setFont(new Font("Tahoma", Font.PLAIN, 14));
        add(pnr);
        
        show = new JButton("Show");
        show.setBounds(370, 80, 120, 30);
        show.setBackground(new Color(0, 102, 204));
        show.setForeground(Color.BLACK);
        show.setFocusPainted(false);
        show.addActionListener(this);
        add(show);

        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBounds(100, 140, 600, 350);
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        add(card);

        lpnr = createLabel(card, "PNR:", 30);
        lticket = createLabel(card, "Ticket:", 70);
        laadhar = createLabel(card, "Aadhar:", 110);
        lname = createLabel(card, "Name:", 150);
        lnat = createLabel(card, "Nationality:", 190);
        lfname = createLabel(card, "Flight:", 230);
        lfcode = createLabel(card, "Code:", 270);
        lsrc = createLabel(card, "From:", 310);
        ldes = createLabel(card, "To:", 350);
        ldate = createLabel(card, "Date:", 390);

        setSize(800, 550);
        setLocation(400, 150);
        setVisible(true);
    }

    private JLabel createLabel(JPanel panel, String text, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(30, y, 500, 25);
        lbl.setFont(new Font("Tahoma", Font.PLAIN, 15));
        panel.add(lbl);
        return lbl;
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            DB conn = new DB();
            
            String input = pnr.getText().trim();
            String query = "select * from reservation where PNR = '" + input + "'";
            ResultSet rs = conn.s.executeQuery(query);
            
            if (!rs.next()) {
                JOptionPane.showMessageDialog(null, "No Record Found");
                return;
            }
            
            lpnr.setText("PNR: " + rs.getString("PNR"));
            lticket.setText("Ticket: " + rs.getString("TICKET"));
            laadhar.setText("Aadhar: " + rs.getString("aadhar"));
            lname.setText("Name: " + rs.getString("name"));
            lnat.setText("Nationality: " + rs.getString("nationality"));
            lfname.setText("Flight: " + rs.getString("flightname"));
            lfcode.setText("Code: " + rs.getString("flightcode"));
            lsrc.setText("From: " + rs.getString("src"));
            ldes.setText("To: " + rs.getString("des"));
            ldate.setText("Date: " + rs.getString("ddate"));
            
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new JourneyDetails();
    }
}