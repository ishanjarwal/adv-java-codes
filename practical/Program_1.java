import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Program_1 {
    public static void main(String[] args) throws Exception {

        String url = "jdbc:mariadb://localhost:3306/";
        String user = "root";
        String password = "admin@123";

        try {
            // 1. Load Driver
            // Class.forName("com.mysql.cj.jdbc.Driver");
            Class.forName("org.mariadb.jdbc.Driver");

            // 2. Connect to MySQL Server (no database yet)
            Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement();

            // 3. Create Database
            String createDB = "CREATE DATABASE IF NOT EXISTS college";
            stmt.executeUpdate(createDB);
            System.out.println("Database created successfully");

            // 4. Use Databse
            stmt.execute("USE college");

            // 5. Create Table
            String createTable = "CREATE TABLE IF NOT EXISTS student (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(50), " +
                    "marks INT)";
            stmt.executeUpdate(createTable);
            System.out.println("Table created successfully");

            // 6. Insert records
            // String insert1 = "INSERT INTO student VALUES (1, 'Rahul', 85)";
            // String insert2 = "INSERT INTO student VALUES (2, 'Anjali', 90)";
            // String insert3 = "INSERT INTO student VALUES (3, 'Aman', 78)";

            // stmt.execute(insert1);
            // stmt.execute(insert2);
            // stmt.execute(insert3);

            // 7. Fetch and display data
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            System.out.println("\n ID Name Marks");
            System.out.println("----------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getInt("marks"));
            }

            // 8. close resources
            rs.close();
            stmt.close();
            con.close();
        } catch (Exception e) {
            // handle exception
            e.printStackTrace();

        }
    }
}
