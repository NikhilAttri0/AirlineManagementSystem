package airlinemanagementsystem;

import java.sql.*;

public class DB {
    
    Connection c;
    Statement s;
    
    public DB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql:///airlinemanagementsystem", "root", "Zatchbell@10");
            s = c.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
