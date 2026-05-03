package airlinemanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class FlightInfo extends JFrame {

    JTable table;

    public FlightInfo() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        String[] columnNames = {
            "f_code",
            "f_name",
            "source",
            "destination"
        };

        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);

        table.setBackground(Color.WHITE);
        table.setForeground(Color.BLACK);
        table.setGridColor(Color.BLACK);
        table.setRowHeight(30);
        table.setFont(new Font("Tahoma", Font.PLAIN, 14));

        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 14));
        table.getTableHeader().setBackground(Color.WHITE);
        table.getTableHeader().setForeground(Color.BLACK);

        try {
            DB conn = new DB();

            ResultSet rs = conn.s.executeQuery("select * from flight");

            while (rs.next()) {
                String flightCode = rs.getString("f_code");
                String flightName = rs.getString("f_name");
                String source = rs.getString("source");
                String destination = rs.getString("destination");

                model.addRow(new Object[]{
                    flightCode,
                    flightName,
                    source,
                    destination
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 0, 800, 500);
        add(jsp);

        setSize(800, 500);
        setLocation(400, 200);
        setVisible(true);
    }

    public static void main(String[] args) {
        new FlightInfo();
    }
}