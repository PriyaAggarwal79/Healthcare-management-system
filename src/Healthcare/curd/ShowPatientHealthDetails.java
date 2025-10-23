package Healthcare.curd;

import Healthcare.Login.DBConnection;
import Healthcare.homepage.*;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class ShowPatientHealthDetails extends JFrame {
    Font f;
    JTable table;
    Vector<Vector<Object>> data;
    Vector<String> columnNames;
    JScrollPane sp;
    String role, name, username, password, p_username;
    boolean showButtons;

    public ShowPatientHealthDetails(String role, String name, String username, String password, String p_username, boolean showButtons) {
        super("Patient Health Details");

        this.role = role;
        this.name = name;
        this.username = username;
        this.password = password;
        this.p_username = p_username;
        this.showButtons = showButtons;

        setSize(1500, 500);
        setLocation(1, 1);
        setLayout(new BorderLayout());

        f = new Font("MS UI Gothic", Font.BOLD, 15);

        // Load data
        loadDataFromDatabase();

        // Create Table
        table = new JTable(data, columnNames);
        table.setFont(f);
        table.setRowHeight(25);
        sp = new JScrollPane(table);

        // Add Table
        add(sp, BorderLayout.CENTER);

        // Buttons Panel
        if (showButtons) {
            JPanel buttonPanel = new JPanel();
            JButton backBtn = new JButton("Back");
            JButton addRowBtn = new JButton("Add Row");
            buttonPanel.add(backBtn);
            buttonPanel.add(addRowBtn);
            add(buttonPanel, BorderLayout.SOUTH);

            backBtn.addActionListener(e -> {
                dispose();
                switch (role.toLowerCase()) {
                    case "admin":
                        new AdminHomePage("admin", name, username, password);
                        break;
                    case "doctor":
                        new DoctorHomePage("doctor",name, username, password);
                        break;
                    case "receptionist":
                        new ReceptionistHomePage("receptionist",name, username, password);
                        break;
                    default:
                        JOptionPane.showMessageDialog(this, "Unknown role. Cannot go back.");
                }
            });

            addRowBtn.addActionListener(e -> addNewRow());
        }

        setVisible(true);
    }

    void loadDataFromDatabase() {
        data = new Vector<>();
        columnNames = new Vector<>();
        try {
            DBConnection obj = new DBConnection();
            String q = "SELECT * FROM " + p_username;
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
            JOptionPane.showMessageDialog(this, "Failed to load data. Please check the username/table name.");
        }
    }

    void addNewRow() {
        JTextField dName = new JTextField(20);
        JTextField cstatus = new JTextField(20);
        JTextField pstatus = new JTextField(20); 
        JTextField treatment = new JTextField(20);
        JTextField medicine = new JTextField(20);
        JTextField doctorName = new JTextField(20);
        JTextField d_id = new JTextField(20);
        JTextField checkUpdate = new JTextField(20);

        JPanel panel = new JPanel(new GridLayout(0, 2));
        panel.add(new JLabel("Disease Name:"));
        panel.add(dName);
        panel.add(new JLabel("Current Status:"));
        panel.add(cstatus);
        panel.add(new JLabel("Previous Status:"));
        panel.add(pstatus);
        panel.add(new JLabel("Treatment:"));
        panel.add(treatment);
        panel.add(new JLabel("Medicine:"));
        panel.add(medicine);
         panel.add(new JLabel("Doctore Name:"));
        panel.add(doctorName);
         panel.add(new JLabel("Doctor-Id:"));
        panel.add(d_id);
        panel.add(new JLabel("Check Up Date:"));
        panel.add(checkUpdate);

        int result = JOptionPane.showConfirmDialog(null, panel, "Add New Patient Health Record",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                DBConnection obj = new DBConnection();
                String insertQuery = "INSERT INTO " + p_username +
                        " (dieasesName, CurrentStatus, PreviousStatus, Treatment, Medicine, DoctorName, D_id, CheckUpDate) VALUES (?, ?, ?, ?, ?, ?,?,?)";
                PreparedStatement ps = obj.con.prepareStatement(insertQuery);
                ps.setString(1, dName.getText());
                ps.setString(2, cstatus.getText());
                ps.setString(3, pstatus.getText());
                ps.setString(4, treatment.getText());
                ps.setString(5, medicine.getText());
                ps.setString(6, doctorName.getText());
                ps.setString(7, d_id.getText());
                ps.setString(8, checkUpdate.getText());
                ps.executeUpdate();

                // Refresh table
                loadDataFromDatabase();
                table.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error while adding data.");
            }
        }
    }
}
