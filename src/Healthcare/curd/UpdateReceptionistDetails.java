package Healthcare.curd;

import Healthcare.Login.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import Healthcare.homepage.*;

public class UpdateReceptionistDetails extends JFrame {
    JLabel welcomeLabel;
    JTextField t1, t2, t3, t4, t5, t6, t7, t8;

    public UpdateReceptionistDetails(String role, String name, String username, String password, String recepId) {
        setTitle("Update Profile Details");
        setSize(800, 600);
        setLocation(300, 100);
        setLayout(null);
        setResizable(false);

        JLabel background = new JLabel();
        background.setBounds(0, 0, 800, 600);
        background.setLayout(null);

        ImageIcon imge = new ImageIcon(ClassLoader.getSystemResource("img/admin1.jpg"));
        Image il = imge.getImage().getScaledInstance(800, 600, Image.SCALE_SMOOTH);
        background.setIcon(new ImageIcon(il));

        welcomeLabel = new JLabel("Edit Profile");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 30));
        welcomeLabel.setForeground(Color.BLACK);
        welcomeLabel.setBounds(20, 0, 400, 50);
        background.add(welcomeLabel);

        String[] labels = {"Name:", "City:", "Phone no.:", "Email-Id:", "DOB:", "Blood-Type:", "Hospital Name:", "Password:"};
        JTextField[] fields = new JTextField[8];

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

        t1 = fields[0]; // Name
        t2 = fields[1]; // City
        t3 = fields[2]; // Phone
        t4 = fields[3]; // Email
        t5 = fields[4]; // DOB
        t6 = fields[5]; // BloodType
        t7 = fields[6]; // Hospital Name
        t8 = fields[7]; // Password

        // Load data from DB
        try {
            DBConnection obj = new DBConnection();
            String q = "SELECT * FROM receptionist WHERE r_id = ?";
            PreparedStatement pst = obj.con.prepareStatement(q);
            pst.setString(1, recepId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                t1.setText(rs.getString("Name"));
                t2.setText(rs.getString("City"));
                t3.setText(rs.getString("Phone"));
                t4.setText(rs.getString("Email"));
                t5.setText(rs.getString("DOB"));
                t6.setText(rs.getString("BloodType"));
                t7.setText(rs.getString("HospitalName"));
                t8.setText(rs.getString("Password"));
            } else {
                JOptionPane.showMessageDialog(null, "Receptionist ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
                dispose();
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error!", "Error", JOptionPane.ERROR_MESSAGE);
            dispose();
            return;
        }

        // Save Button
        JButton save = new JButton("Save");
        save.setBounds(250, 500, 100, 30);
        background.add(save);

        // Back Button
        JButton back = new JButton("Back");
        back.setBounds(450, 500, 100, 30);
        background.add(back);

        // Save Button Logic
        save.addActionListener(e -> {
            try {
                DBConnection obj = new DBConnection();
                String q = "UPDATE receptionist SET name=?, city=?, phone=?, email=?, dob=?, bloodtype=?, hospitalname=?, password=? WHERE r_id=?";
                PreparedStatement pst = obj.con.prepareStatement(q);
                pst.setString(1, t1.getText());
                pst.setString(2, t2.getText());
                pst.setString(3, t3.getText());
                pst.setString(4, t4.getText());
                pst.setString(5, t5.getText());
                pst.setString(6, t6.getText());
                pst.setString(7, t7.getText());
                pst.setString(8, t8.getText());
                pst.setString(9, recepId);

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

        // Back Button Logic
        back.addActionListener(e -> {
            this.setVisible(false);
            switch (role.toLowerCase()) {
                case "admin":
                    new AdminHomePage("admin", name, username, password);
                    break;
                case "doctor":
                    new DoctorHomePage("doctor", name, username, password);
                    break;
                case "receptionist":
                    new ReceptionistHomePage("receptionist", name, username, password);
                    break;
                default:
                    JOptionPane.showMessageDialog(this, "Unknown role");
            }
        });

        add(background);
        setVisible(true);
    }
}
