import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Program_2 {
    public static void main(String[] args) {
        String url = "jdbc:mariadb://localhost:3306/college";
        String user = "root";
        String password = "admin@123";

        try {
            // 1. Load Driver
            Class.forName("org.mariadb.jdbc.Driver");

            // 2. Connect to Database
            Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement();

            // 3. Create Table
            String createTable = "CREATE TABLE IF NOT EXISTS student (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(50), " +
                    "marks INT)";
            stmt.executeUpdate(createTable);
            System.out.println("Table created successfully");

            // 4. Insert records (ignore duplicates)
            stmt.executeUpdate("DELETE FROM student"); // clean start

            stmt.executeUpdate("INSERT INTO student VALUES (1, 'Rahul', 85)");
            stmt.executeUpdate("INSERT INTO student VALUES (2, 'Anjali', 90)");
            stmt.executeUpdate("INSERT INTO student VALUES (3, 'Aman', 78)");
            stmt.executeUpdate("INSERT INTO student VALUES (4, 'Om', 25)");
            stmt.executeUpdate("INSERT INTO student VALUES (5, 'Shivam', 100)");

            System.out.println("\nInitial Data:");
            displayData(stmt);

            // 5. Update record
            String update = "UPDATE student SET marks = 38 WHERE id = 2";
            stmt.executeUpdate(update);

            System.out.println("\nAfter UPDATE:");
            displayData(stmt);

            // 6. Delete record
            String delete = "DELETE FROM student WHERE id = 1";
            stmt.executeUpdate(delete);

            System.out.println("\nAfter DELETE:");
            displayData(stmt);

            // 7. Close resources
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Method to fetch and display data
    static void displayData(Statement stmt) throws Exception {
        ResultSet rs = stmt.executeQuery("SELECT * FROM student");

        System.out.println("ID  Name     Marks");
        System.out.println("-------------------");

        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + "   " +
                            rs.getString("name") + "   " +
                            rs.getInt("marks"));
        }
        rs.close();
    }
}
