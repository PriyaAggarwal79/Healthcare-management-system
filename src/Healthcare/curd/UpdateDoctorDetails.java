package Healthcare.curd;

import Healthcare.Login.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import Healthcare.homepage.*;

public class UpdateDoctorDetails extends JFrame {
    JLabel welcomeLabel, l1, l2, l3, l4, l5, l6, l7, l8, l9;
    JTextField t1, t2, t3, t4, t5, t6, t7, t8, t9;
    String doctorId;

    public UpdateDoctorDetails(String role, String name, String username, String password, String doctorId) {
        this.doctorId=doctorId;
        setTitle("Update Profile Details");
        setSize(800, 700);
        setLocation(300, 100);
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel background = new JLabel();
        background.setBounds(0, 0, 800, 700);
        background.setLayout(null);

        ImageIcon imge = new ImageIcon(ClassLoader.getSystemResource("img/admin1.jpg"));
        Image il = imge.getImage().getScaledInstance(800, 700, Image.SCALE_SMOOTH);
        background.setIcon(new ImageIcon(il));

        welcomeLabel = new JLabel("Edit Profile");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 30));
        welcomeLabel.setForeground(Color.BLACK);
        welcomeLabel.setBounds(20, 0, 400, 50);
        background.add(welcomeLabel);

        // UI labels & text fields
        String[] labels = {"Name:", "City:", "Phone no.:", "Email-Id:", "DOB:", "Blood-Type:", "Hospital Name:", "Specialization:", "Password:"};
        JTextField[] fields = new JTextField[9];

        int y = 50;
        for (int i = 0; i < labels.length; i++) {
            JLabel label = new JLabel(labels[i]);
            label.setBounds(80, y, 150, 30);
            label.setFont(new Font("Arial", Font.BOLD, 20));
            label.setForeground(Color.BLACK);
            background.add(label);

            fields[i] = new JTextField();
            fields[i].setBounds(250, y, 150, 30);
            fields[i].setEditable(true);
            background.add(fields[i]);

            y += 50;
        }

        // Assigning fields to variables for clarity
        t1 = fields[0]; t2 = fields[1]; t3 = fields[2]; t4 = fields[3]; t5 = fields[4];
        t6 = fields[5]; t7 = fields[6]; t8 = fields[7]; t9 = fields[8];

        // Check if doctor exists
        boolean found;
        try {
            DBConnection obj = new DBConnection();
            String q = "SELECT * FROM doctor WHERE d_id = '" + doctorId + "'";
            ResultSet rs = obj.st.executeQuery(q);

            if (rs.next()) {
                found = true;
                t1.setText(rs.getString("Name"));
                t2.setText(rs.getString("City"));
                t3.setText(rs.getString("Phone"));
                t4.setText(rs.getString("Email"));
                t5.setText(rs.getString("DOB"));
                t6.setText(rs.getString("BloodType"));
                t7.setText(rs.getString("HospitalName"));
                t8.setText(rs.getString("Specialization"));
                t9.setText(rs.getString("Password"));
            } else {
                found=false;
                JOptionPane.showMessageDialog(this, "Doctor ID not found!");
                this.dispose(); // Close the frame if not found
                return;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Buttons
        JButton save = new JButton("Save");
        save.setBounds(250, 500, 100, 30);
        background.add(save);

        JButton back = new JButton("Back");
        back.setBounds(450, 500, 100, 30);
        background.add(back);

        // Save button logic
        save.addActionListener(e -> {
            try {
                DBConnection obj = new DBConnection();
                String q = "UPDATE doctor SET name=?, city=?, phone=?, email=?, dob=?, bloodtype=?, hospitalname=?, specialization=?, password=? WHERE d_id=?";
                PreparedStatement ps = obj.con.prepareStatement(q);

                ps.setString(1, t1.getText());
                ps.setString(2, t2.getText());
                ps.setString(3, t3.getText());
                ps.setString(4, t4.getText());
                ps.setString(5, t5.getText());
                ps.setString(6, t6.getText());
                ps.setString(7, t7.getText());
                ps.setString(8, t8.getText());
                ps.setString(9, t9.getText());
                ps.setString(10, doctorId);

                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Profile Updated!");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Back button logic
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
