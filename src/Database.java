import com.mysql.cj.protocol.Resultset;

import java.sql.*;

public class Database {
    public static void main(String[] args) {
        // Database connection details
        String url = "jdbc:mysql://localhost:3306/users";
        String user = "root"; // your MySQL username
        String password = "";       // your MySQL password

        try {
            // Load MySQL JDBC Driver (optional for Java 6+, but good to be explicit)
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("JDBC Driver loaded successfully!");

            // Establish connection
            try (Connection con = DriverManager.getConnection(url, user, password)) {
                System.out.println("✅ Connection succeeded!");
                // Do something here if you want to test a query
                //Create statement
                Statement stmt = con.createStatement();
                String sql = "INSERT INTO myusers (id, name, roll)VALUES (2,'Ram',20)";
                stmt.executeUpdate(sql);
                //selectquery
                String sql = "SELECT * FROM myusers";
                ResultSet rs = stmt.executeQuery(sql);
                while(rs.next()){
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    int roll = rs.getInt("roll");
                    System.out.println("id:"+ id+" Name:" + name + " roll:" +roll);

                }
            }

            System.out.println("🔒 Connection closed successfully!");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("❌ Database connection failed!");
            e.printStackTrace();
        }
    }
}
