package Healthcare.curd;

import Healthcare.Login.DBConnection;
import Healthcare.homepage.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Vector;

public class ShowReceptionists extends JFrame {
    
     Font f;
    JTable table;
    Vector<Vector<Object>> data;
    Vector<String> columnNames;
    JScrollPane sp;
    String role, name, username, password;

    public ShowReceptionists(String role, String name, String username, String password) {
        super("All Receptionist");

        this.role = role;
        this.name = name;
        this.username = username;
        this.password = password;

        setSize(1500, 500);
        setLocation(1, 1);
        setLayout(new BorderLayout());

        f = new Font("MS UI Gothic", Font.BOLD, 15);

        // Load Data
        loadDataFromDatabase();

        // Create Table
        table = new JTable(data, columnNames);
        table.setFont(f);
        table.setRowHeight(25);
        sp = new JScrollPane(table);

        add(sp, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        JButton backButton = new JButton("Back");
        JButton addButton = new JButton("Add a new receptionist");
        JButton deleteButton = new JButton("Remove a receptionist");

        buttonPanel.add(backButton);
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Back button action
        backButton.addActionListener(e -> {
            this.setVisible(false);
            switch (role.toLowerCase()) {
                case "admin":
                    new AdminHomePage("admin",name, username, password);
                    break;
                case "doctor":
                    new DoctorHomePage("doctor",name, username, password);
                    break;
                case "receptionist":
                    new ReceptionistHomePage("receptionist",name, username, password);
                    break;
                default:
                    JOptionPane.showMessageDialog(this, "Unknown role");
            }
        });

        // Add Row Action (Link to actual form if needed)
        addButton.addActionListener(e -> {
            new AddReceptionist(role, name,username, password); // or custom form
            this.setVisible(false);
        });

        // Delete Row Action
        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                String r_Id = table.getValueAt(selectedRow, 0).toString(); // Assuming ID is in first column
                deleteReceptionistFromDatabase(r_Id);
                data.remove(selectedRow);
                table.updateUI();
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to delete.");
            }
        });

        setVisible(true);
    }

    private void loadDataFromDatabase() {
        data = new Vector<>();
        columnNames = new Vector<>();
        try {
            DBConnection obj = new DBConnection();
            String q = "SELECT * FROM receptionist";
            ResultSet rs = obj.st.executeQuery(q);

            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();

            // Column names
            for (int i = 1; i <= columnCount; i++) {
                columnNames.add(rsmd.getColumnName(i));
            }

            // Row data
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.add(rs.getObject(i));
                }
                data.add(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteReceptionistFromDatabase(String id) {
        try {
            DBConnection obj = new DBConnection();
            String q = "DELETE FROM receptionist WHERE r_id = '" + id + "'";
            int result = obj.st.executeUpdate(q);
            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Receptionist deleted successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Error deleting receptionist.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
