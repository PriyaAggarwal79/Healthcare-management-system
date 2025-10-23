package Healthcare.curd;

import Healthcare.Login.DBConnection;
import Healthcare.homepage.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Vector;

public class ShowAllAdmin extends JFrame {
    Font f;
    JTable table;
    Vector<Vector<Object>> data;
    Vector<String> columnNames;
    JScrollPane sp;
    String  name, username, password;

    public ShowAllAdmin( String name, String username, String password) {
        super("All Admins");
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

        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton backButton = new JButton("Back");
        JButton addButton = new JButton("Add Admin");
        JButton deleteButton = new JButton("Remove Admin");

        buttonPanel.add(backButton);
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Back button action
        backButton.addActionListener(e -> {
            this.setVisible(false);
            new AdminHomePage("admin",name, username, password);
        });

        // Add Admin
        addButton.addActionListener(e -> {
             AdminHomePage adminPage = new AdminHomePage("admin", name, username, password);
             new AddAdmin(adminPage);
             this.setVisible(false);
        });

        // Delete Admin
        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                String adminId = table.getValueAt(selectedRow, 0).toString(); // Assuming ID is in the first column
                deleteAdminFromDatabase(adminId);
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
            String q = "SELECT * FROM admin";
            ResultSet rs = obj.st.executeQuery(q);

            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                columnNames.add(rsmd.getColumnName(i));
            }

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

    private void deleteAdminFromDatabase(String id) {
        try {
            DBConnection obj = new DBConnection();
            String q = "DELETE FROM admin WHERE admin_id = '" + id + "'";
            int result = obj.st.executeUpdate(q);
            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Admin deleted successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Error deleting admin.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
