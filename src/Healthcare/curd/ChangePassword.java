package Healthcare.curd;

import Healthcare.Login.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import Healthcare.homepage.*;

public class ChangePassword extends JFrame {

    JLabel welcomeLabel;

    public ChangePassword(String role,String name, String username, String password) {
        setTitle("Change Password");
        setSize(500, 500);
        setLocation(300, 100);
        setLayout(null);
        setResizable(false);

        JLabel background = new JLabel();
        background.setBounds(0, 0, 500, 500);
        background.setLayout(null);

        ImageIcon imge = new ImageIcon(ClassLoader.getSystemResource("img/admin1.jpg"));
        Image il = imge.getImage().getScaledInstance(500, 500, Image.SCALE_SMOOTH);
        background.setIcon(new ImageIcon(il));

        welcomeLabel = new JLabel("Change Password");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 30));
        welcomeLabel.setForeground(Color.BLACK);
        welcomeLabel.setBounds(100, 20, 400, 40);
        background.add(welcomeLabel);

        JLabel oldLabel = new JLabel("Old Password:");
        oldLabel.setFont(new Font("Arial", Font.BOLD, 16));
        oldLabel.setBounds(50, 100, 150, 30);
        background.add(oldLabel);

        JPasswordField oldPass = new JPasswordField();
        oldPass.setBounds(200, 100, 200, 30);
        background.add(oldPass);

        JLabel newLabel = new JLabel("New Password:");
        newLabel.setFont(new Font("Arial", Font.BOLD, 16));
        newLabel.setBounds(50, 150, 150, 30);
        background.add(newLabel);

        JPasswordField newPass = new JPasswordField();
        newPass.setBounds(200, 150, 200, 30);
        background.add(newPass);

        JButton update = new JButton("Update");
        update.setBounds(120, 250, 100, 30);
        background.add(update);

        JButton back = new JButton("Back");
        back.setBounds(260, 250, 100, 30);
        background.add(back);

        update.addActionListener(e -> {
            try {
                DBConnection obj = new DBConnection();
                String old = new String(oldPass.getPassword());

                String q = "SELECT * FROM '"+role+"' WHERE username='" + username + "' AND password='" + old + "'";
                ResultSet rs = obj.st.executeQuery(q);

                if (rs.next()) {
                    String newPassword = new String(newPass.getPassword());
                    String uq = "UPDATE '"+role+"' SET password='" + newPassword + "' WHERE username='" + username + "'";
                    obj.st.executeUpdate(uq);
                    JOptionPane.showMessageDialog(null, "Password Changed Successfully!");
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect Old Password");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        back.addActionListener(e -> {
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
                case "patient":
                    new PatientHomePage("patient",name, username, password);
                    break;
                default:
                    JOptionPane.showMessageDialog(this, "Unknown role");
            }
        });

        add(background);
        setVisible(true);
    }
}
