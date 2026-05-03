package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;

public class FlightBooking extends JFrame implements ActionListener {
    
    JTextField adhar;
    JLabel name, lbGender, lbname, lbcode, nationality, address;
    JButton bookflight, fetchButton, flight;
    JDateChooser date;
    Choice source, destination;
    
    public FlightBooking() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        // Background Image
        ImageIcon i1 = new ImageIcon("/Users/nikhilattri/NetBeansProjects/AirlineManagementSystem/src/main/java/airlinemanagementsystem/icons/details.jpg");
        Image i2 = i1.getImage().getScaledInstance(1100, 700, Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        JLabel lblimage = new JLabel(image);
        lblimage.setBounds(0, 0, 1100, 700);
        add(lblimage);
        
        JLabel heading = new JLabel("Book Flight");
        heading.setBounds(420, 20, 500, 35);
        heading.setFont(new Font("TIMES", Font.PLAIN, 32));
        heading.setForeground(Color.BLUE);
        lblimage.add(heading);
        
        JLabel lblaadhar = new JLabel("Aadhar");
        lblaadhar.setBounds(60, 80, 150, 25);
        lblaadhar.setFont(new Font("TIMES", Font.PLAIN, 16));
        lblaadhar.setForeground(Color.WHITE);
        lblimage.add(lblaadhar);
        
        adhar = new JTextField();
        adhar.setBounds(220, 80, 150, 25);
        lblimage.add(adhar);
        
        fetchButton = new JButton("Fetch User");
        fetchButton.setBackground(Color.BLACK);
        fetchButton.setForeground(Color.BLACK);
        fetchButton.setBounds(380, 80, 120, 25);
        fetchButton.addActionListener(this);
        lblimage.add(fetchButton);
        
        // Name
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(60, 130, 150, 25);
        lblname.setFont(new Font("TIMES", Font.PLAIN, 16));
        lblname.setForeground(Color.WHITE);
        lblimage.add(lblname);
        
        name = createBoxLabel(220, 130);
        lblimage.add(name);
        
        // Nationality
        JLabel lblnationality = new JLabel("Nationality");
        lblnationality.setBounds(60, 180, 150, 25);
        lblnationality.setFont(new Font("TIMES", Font.PLAIN, 16));
        lblnationality.setForeground(Color.WHITE);
        lblimage.add(lblnationality);
        
        nationality = createBoxLabel(220, 180);
        lblimage.add(nationality);
        
        // Address
        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(60, 230, 150, 25);
        lbladdress.setFont(new Font("TIMES", Font.PLAIN, 16));
        lbladdress.setForeground(Color.WHITE);
        lblimage.add(lbladdress);
        
        address = createBoxLabel(220, 230);
        lblimage.add(address);
        
        // Gender
        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(60, 280, 150, 25);
        lblgender.setFont(new Font("TIMES", Font.PLAIN, 16));
        lblgender.setForeground(Color.WHITE);
        lblimage.add(lblgender);
        
        lbGender = createBoxLabel(220, 280);
        lblimage.add(lbGender);
        
        // Source
        JLabel lblsource = new JLabel("Source");
        lblsource.setBounds(60, 330, 150, 25);
        lblsource.setFont(new Font("TIMES", Font.PLAIN, 16));
        lblsource.setForeground(Color.WHITE);
        lblimage.add(lblsource);
        
        source = new Choice();
        source.setBounds(220, 330, 150, 25);
        lblimage.add(source);
        
        // Destination
        JLabel lbldest = new JLabel("Destination");
        lbldest.setBounds(60, 380, 150, 25);
        lbldest.setFont(new Font("TIMES", Font.PLAIN, 16));
        lbldest.setForeground(Color.WHITE);
        lblimage.add(lbldest);
        
        destination = new Choice();
        destination.setBounds(220, 380, 150, 25);
        lblimage.add(destination);
        
        try {
            DB c = new DB();
            String query = "select * from flight";
            ResultSet rs = c.s.executeQuery(query);
            
            while (rs.next()) {
                source.add(rs.getString("source"));
                destination.add(rs.getString("destination"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        flight = new JButton("Fetch Flights");
        flight.setBackground(Color.BLACK);
        flight.setForeground(Color.BLACK);
        flight.setBounds(380, 380, 120, 25);
        flight.addActionListener(this);
        lblimage.add(flight);
        
        // Flight Name
        JLabel lblfname = new JLabel("Flight Name");
        lblfname.setBounds(60, 430, 150, 25);
        lblfname.setFont(new Font("TIMES", Font.PLAIN, 16));
        lblfname.setForeground(Color.WHITE);
        lblimage.add(lblfname);
        
        lbname = createBoxLabel(220, 430);
        lblimage.add(lbname);
        
        // Flight Code
        JLabel lblfcode = new JLabel("Flight Code");
        lblfcode.setBounds(60, 480, 150, 25);
        lblfcode.setFont(new Font("TIMES", Font.PLAIN, 16));
        lblfcode.setForeground(Color.WHITE);
        lblimage.add(lblfcode);
        
        lbcode = createBoxLabel(220, 480);
        lblimage.add(lbcode);
        
        // Date
        JLabel lbldate = new JLabel("Date of Travel");
        lbldate.setBounds(60, 530, 150, 25);
        lbldate.setFont(new Font("TIMES", Font.PLAIN, 16));
        lbldate.setForeground(Color.WHITE);
        lblimage.add(lbldate);
        
        date = new JDateChooser();
        date.setBounds(220, 530, 150, 25);
        lblimage.add(date);
        
        // Button
        bookflight = new JButton("Book Flight");
        bookflight.setBackground(Color.BLACK);
        bookflight.setForeground(Color.BLACK);
        bookflight.setBounds(220, 580, 150, 30);
        bookflight.addActionListener(this);
        lblimage.add(bookflight);
        
        setSize(1100, 700);
        setLocation(200, 50);
        setVisible(true);
    }


    private JLabel createBoxLabel(int x, int y) {
        JLabel label = new JLabel();
        label.setBounds(x, y, 150, 25);
        label.setOpaque(true);
        label.setBackground(Color.WHITE);
        label.setForeground(Color.BLACK);
        label.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        return label;
    }
    
    public void actionPerformed(ActionEvent ae) {
        
        if (ae.getSource() == fetchButton) {
            String aadhar = adhar.getText();
            
            try {
                DB conn = new DB();
                
                String query = "select * from passenger where aadhar = '" + aadhar + "'";
                ResultSet rs = conn.s.executeQuery(query);
                
                if (rs.next()) {
                    name.setText(rs.getString("name"));
                    nationality.setText(rs.getString("nationality"));
                    address.setText(rs.getString("address"));
                    lbGender.setText(rs.getString("gender"));
                } else {
                    JOptionPane.showMessageDialog(null, "Please enter correct aadhar");
                }
                
            } catch (Exception e) {
                e.printStackTrace();
            }
            
        } else if (ae.getSource() == flight) {
            
            String src = source.getSelectedItem();
            String dest = destination.getSelectedItem();
            
            try {
                DB conn = new DB();
                
                String query = "select * from flight where source = '" + src + "' and destination = '" + dest + "'";
                ResultSet rs = conn.s.executeQuery(query);
                
                if (rs.next()) {
                    lbname.setText(rs.getString("f_name"));
                    lbcode.setText(rs.getString("f_code"));
                } else {
                    JOptionPane.showMessageDialog(null, "No Flights Found");
                }
                
            } catch (Exception e) {
                e.printStackTrace();
            }
            
        } else {
            
            Random random = new Random();
            
            String aadhar = adhar.getText();
            String passengerName = this.name.getText();
            String passengerNationality = this.nationality.getText();
            String flightname = lbname.getText();
            String flightcode = lbcode.getText();
            String src = source.getSelectedItem();
            String des = destination.getSelectedItem();
            String ddate = ((JTextField) date.getDateEditor().getUiComponent()).getText();

            String pnr = "PNR-" + random.nextInt(1000000);
            String ticket = "TIC-" + random.nextInt(10000);
            
            try {
                DB conn = new DB();
                
                String query = "insert into reservation values('"
                        + pnr + "', '"
                        + ticket + "', '"
                        + aadhar + "', '"
                        + passengerName + "', '"
                        + passengerNationality + "', '"
                        + flightname + "', '"
                        + flightcode + "', '"
                        + src + "', '"
                        + des + "', '"
                        + ddate + "')";
                
                conn.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null,
                        "Ticket Booked Successfully\nYour PNR No: " + pnr);

                setVisible(false);
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void main(String[] args) {
        new FlightBooking();
    }
}