import classes.Students;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        Connection connection = null;
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establish connection
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bancogeneral", "root", "154789"
            );
            
            if (connection != null){
                System.out.print("se conecto");
            }
            connection.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
