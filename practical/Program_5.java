import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Program_5 extends JFrame {

    private JTextField rollField, nameField, contactField, addressField;
    private JTextArea statusArea;
    private JTable table;
    private DefaultTableModel tableModel;
    private Connection conn;

    // Database credentials
    String URL = "jdbc:mariadb://localhost:3306/college_2";
    String USER = "root";
    String PASSWORD = "admin@123";

    public Program_5() {
        setTitle("Student Management System");
        setSize(800, 600);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));

        formPanel.add(new JLabel("Roll Number:"));
        rollField = new JTextField();
        formPanel.add(rollField);

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Contact:"));
        contactField = new JTextField();
        formPanel.add(contactField);

        formPanel.add(new JLabel("Address:"));
        addressField = new JTextField();
        formPanel.add(addressField);

        JButton insertBtn = new JButton("Insert");
        formPanel.add(insertBtn);

        JButton refreshBtn = new JButton("Refresh Table");
        formPanel.add(refreshBtn);

        add(formPanel, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(new String[] { "Roll No", "Name", "Contact", "Address" });
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Status Area
        statusArea = new JTextArea(5, 10);
        statusArea.setEditable(false);
        add(new JScrollPane(statusArea), BorderLayout.SOUTH);

        // Button Actions
        insertBtn.addActionListener(e -> insertStudent());
        refreshBtn.addActionListener(e -> loadStudents());

        connectDatabase();
        createTable();
        loadStudents();
    }

    private void connectDatabase() {
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            statusArea.append("Database Connected Successfully!\n");
        } catch (SQLException e) {
            statusArea.append("Database Connection Failed: " + e.getMessage() + "\n");
        }
    }

    private void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS students (" +
                "roll INT PRIMARY KEY," +
                "name VARCHAR(100)," +
                "contact VARCHAR(15)," +
                "address VARCHAR(200))";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            statusArea.append("Table Checked/Created Successfully!\n");
        } catch (SQLException e) {
            statusArea.append("Table Creation Error: " + e.getMessage() + "\n");
        }
    }

    private void insertStudent() {
        String roll = rollField.getText();
        String name = nameField.getText();
        String contact = contactField.getText();
        String address = addressField.getText();

        if (roll.isEmpty() || name.isEmpty()) {
            statusArea.append("Roll Number and Name are required!\n");
            return;
        }

        String sql = "INSERT INTO students VALUES (?, ?, ?, ?)";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, Integer.parseInt(roll));
            pst.setString(2, name);
            pst.setString(3, contact);
            pst.setString(4, address);

            pst.executeUpdate();
            statusArea.append("Student Inserted Successfully!\n");

            loadStudents();

        } catch (SQLIntegrityConstraintViolationException ex) {
            statusArea.append("Error: Roll Number already exists!\n");
        } catch (SQLException ex) {
            statusArea.append("Insert Error: " + ex.getMessage() + "\n");
        }
    }

    private void loadStudents() {
        tableModel.setRowCount(0);

        String sql = "SELECT * FROM students";

        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                tableModel.addRow(new Object[] {
                        rs.getInt("roll"),
                        rs.getString("name"),
                        rs.getString("contact"),
                        rs.getString("address")
                });
            }

            statusArea.append("Student Table Loaded!\n");

        } catch (SQLException e) {
            statusArea.append("Load Error: " + e.getMessage() + "\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Program_5().setVisible(true));
    }
}
