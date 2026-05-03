package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;

public class TicketCancel extends JFrame implements ActionListener {
    
    JTextField tfpnr;
    JLabel tfname, cancellationno, lblfcode, lbldateoftravel;
    JButton fetchButton, flight;

    public TicketCancel() {

        setLayout(null);

        ImageIcon bgIcon = new ImageIcon("/Users/nikhilattri/NetBeansProjects/AirlineManagementSystem/src/main/java/airlinemanagementsystem/icons/cancel.jpg");
        Image bgImg = bgIcon.getImage().getScaledInstance(800, 450, Image.SCALE_DEFAULT);
        ImageIcon bgFinal = new ImageIcon(bgImg);
        JLabel background = new JLabel(bgFinal);
        background.setBounds(0, 0, 800, 450);
        add(background);

        Random random = new Random();

        JLabel heading = new JLabel("CANCELLATION");
        heading.setBounds(180, 20, 300, 35);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 32));
        heading.setForeground(Color.WHITE);
        background.add(heading);

        JLabel lblaadhar = new JLabel("PNR Number");
        lblaadhar.setBounds(60, 80, 150, 25);
        lblaadhar.setForeground(Color.WHITE);
        background.add(lblaadhar);

        tfpnr = new JTextField();
        tfpnr.setBounds(220, 80, 150, 25);
        background.add(tfpnr);

        fetchButton = new JButton("Show Details");
        fetchButton.setBounds(380, 80, 120, 25);
        fetchButton.addActionListener(this);
        background.add(fetchButton);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(60, 130, 150, 25);
        lblname.setForeground(Color.WHITE);
        background.add(lblname);

        tfname = createBoxLabel(220, 130);
        background.add(tfname);

        JLabel lblnationality = new JLabel("Cancellation No");
        lblnationality.setBounds(60, 180, 150, 25);
        lblnationality.setForeground(Color.WHITE);
        background.add(lblnationality);

        cancellationno = createBoxLabel(220, 180);
        cancellationno.setText("" + random.nextInt(1000000));
        background.add(cancellationno);

        JLabel lbladdress = new JLabel("Flight Code");
        lbladdress.setBounds(60, 230, 150, 25);
        lbladdress.setForeground(Color.WHITE);
        background.add(lbladdress);

        lblfcode = createBoxLabel(220, 230);
        background.add(lblfcode);

        JLabel lblgender = new JLabel("Date");
        lblgender.setBounds(60, 280, 150, 25);
        lblgender.setForeground(Color.WHITE);
        background.add(lblgender);

        lbldateoftravel = createBoxLabel(220, 280);
        background.add(lbldateoftravel);

        flight = new JButton("Cancel");
        flight.setBounds(220, 330, 120, 25);
        flight.addActionListener(this);
        background.add(flight);

        setSize(800, 450);
        setLocation(350, 150);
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
            String pnr = tfpnr.getText();

            try {
                DB conn = new DB();
                String query = "select * from reservation where PNR = '" + pnr + "'";
                ResultSet rs = conn.s.executeQuery(query);

                if (rs.next()) {
                    tfname.setText(rs.getString("name"));
                    lblfcode.setText(rs.getString("flightcode"));
                    lbldateoftravel.setText(rs.getString("ddate"));
                } else {
                    JOptionPane.showMessageDialog(null, "Please enter correct PNR");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == flight) {

            String name = tfname.getText();
            String pnr = tfpnr.getText();
            String cancelno = cancellationno.getText();
            String fcode = lblfcode.getText();
            String date = lbldateoftravel.getText();

            try {
                DB conn = new DB();

                String query = "insert into cancel values('" + pnr + "', '" + name + "', '" + cancelno + "', '" + fcode + "', '" + date + "')";
                conn.s.executeUpdate(query);

                conn.s.executeUpdate("delete from reservation where PNR = '" + pnr + "'");

                JOptionPane.showMessageDialog(null, "Ticket Cancelled");
                setVisible(false);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new TicketCancel();
    }
}