package enrollment_system;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnect {
    
    public static Connection getConnect() {
        Connection con = null;
        try {
            // Siguraduhin na "enrollment_system_26_2" ang name ng DB mo sa phpMyAdmin
            String url = "jdbc:mysql://localhost:3306/enrollment_system_26_2";
            String user = "root"; 
            String password = ""; 
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.out.println("Connection Error: " + e.getMessage());
        }
        return con;
    }
}
