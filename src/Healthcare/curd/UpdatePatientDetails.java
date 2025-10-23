package Healthcare.curd;

import Healthcare.Login.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import Healthcare.homepage.*;

public class UpdatePatientDetails extends JFrame {
    JLabel welcomeLabel, l1, l2, l3, l4, l5, l6, l7;
    JTextField t1, t2, t3, t4, t5, t6, t7;

    public UpdatePatientDetails(String role, String name, String username, String password, String patientId) {
        setTitle("Update Profile Details");
        setSize(800, 500);
        setLocation(300, 100);
        setLayout(null);
        setResizable(false);

        JLabel background = new JLabel();
        background.setBounds(0, 0, 800, 500);
        background.setLayout(null);

        ImageIcon imge = new ImageIcon(ClassLoader.getSystemResource("img/admin1.jpg"));
        Image il = imge.getImage().getScaledInstance(800, 500, Image.SCALE_SMOOTH);
        background.setIcon(new ImageIcon(il));

        welcomeLabel = new JLabel("Edit Profile");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 30));
        welcomeLabel.setForeground(Color.BLACK);
        welcomeLabel.setBounds(20, 0, 400, 50);
        background.add(welcomeLabel);

        // Labels and TextFields
        String[] labels = {"Name:", "City:", "Phone no.:", "Email-Id:", "DOB :", "Blood-Type:", "Password:"};
        JTextField[] fields = new JTextField[7];

        int y = 50;
        for (int i = 0; i < labels.length; i++) {
            JLabel label = new JLabel(labels[i]);
            label.setBounds(80, y, 150, 30);
            label.setFont(new Font("Arial", Font.BOLD, 20));
            label.setForeground(Color.BLACK);
            background.add(label);

            JTextField textField = new JTextField();
            textField.setBounds(250, y, 150, 30);
            textField.setEditable(true);
            background.add(textField);
            fields[i] = textField;

            y += 50;
        }

        // Assign text fields to named variables for clarity
        t1 = fields[0];
        t2 = fields[1];
        t3 = fields[2];
        t4 = fields[3];
        t5 = fields[4];
        t6 = fields[5];
        t7 = fields[6];

        // Check DB for existing patient before populating fields
        try {
            DBConnection obj = new DBConnection();
            String q = "SELECT * FROM patient WHERE p_id = ?";
            PreparedStatement pst = obj.con.prepareStatement(q);
            pst.setString(1, patientId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                t1.setText(rs.getString("Name"));
                t2.setText(rs.getString("City"));
                t3.setText(rs.getString("Phone"));
                t4.setText(rs.getString("Email"));
                t5.setText(rs.getString("DOB"));
                t6.setText(rs.getString("BloodType"));
                t7.setText(rs.getString("Password"));
            } else {
                JOptionPane.showMessageDialog(null, "Patient ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
                dispose(); // Close the frame if not found
                return;
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error!", "Error", JOptionPane.ERROR_MESSAGE);
            dispose();
            return;
        }

        // Buttons
        JButton save = new JButton("Save");
        save.setBounds(250, 430, 100, 30);
        background.add(save);

        JButton back = new JButton("Back");
        back.setBounds(450, 430, 100, 30);
        background.add(back);

        // Save logic
        save.addActionListener(e -> {
            try {
                DBConnection obj = new DBConnection();
                String q = "UPDATE patient SET name=?, city=?, phone=?, email=?, dob=?, bloodtype=?, password=? WHERE p_id=?";
                PreparedStatement pst = obj.con.prepareStatement(q);
                pst.setString(1, t1.getText());
                pst.setString(2, t2.getText());
                pst.setString(3, t3.getText());
                pst.setString(4, t4.getText());
                pst.setString(5, t5.getText());
                pst.setString(6, t6.getText());
                pst.setString(7, t7.getText());
                pst.setString(8, patientId);

                int updated = pst.executeUpdate();
                if (updated > 0) {
                    JOptionPane.showMessageDialog(null, "Profile Updated!");
                } else {
                    JOptionPane.showMessageDialog(null, "Update failed.");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error updating profile.");
            }
        });

        // Back logic
        back.addActionListener(e -> {
            this.setVisible(false);
            switch (role.toLowerCase()) {
                case "admin":
                    new AdminHomePage(role, name, username, password);
                    break;
                case "doctor":
                    new DoctorHomePage(role, name, username, password);
                    break;
                case "receptionist":
                    new ReceptionistHomePage(role, name, username, password);
                    break;
                default:
                    JOptionPane.showMessageDialog(this, "Unknown role");
            }
        });

        add(background);
        setVisible(true);
    }
}
