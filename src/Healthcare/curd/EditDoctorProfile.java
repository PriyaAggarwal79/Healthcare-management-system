package Healthcare.curd;

import Healthcare.Login.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import Healthcare.homepage.DoctorHomePage;

public class EditDoctorProfile extends JFrame{
    JLabel welcomeLabel, l1, l2, l3, l4,l5,l6,l7,l8;
    JTextField t1, t2, t3, t4,t5,t6,t7,t8;

    public EditDoctorProfile(String username, String password, DoctorHomePage parent) {
        setTitle("Edit Profile");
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

        l1 = new JLabel("Name:");
        l1.setBounds(80, 50, 150, 30);
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        l1.setForeground(Color.BLACK);
        background.add(l1);

        t1 = new JTextField();
        t1.setBounds(250, 50, 150, 30);
        t1.setEditable(true);
        background.add(t1);

        l2 = new JLabel("City:");
        l2.setBounds(80, 100, 150, 30);
        l2.setFont(new Font("Arial", Font.BOLD, 20));
        l2.setForeground(Color.BLACK);
        background.add(l2);

        t2 = new JTextField();
        t2.setBounds(250, 100, 150, 30);
        t2.setEditable(true);
        background.add(t2);

        l3 = new JLabel("Phone no.:");
        l3.setBounds(80, 150, 150, 30);
        l3.setFont(new Font("Arial", Font.BOLD, 20));
        l3.setForeground(Color.BLACK);
        background.add(l3);

        t3 = new JTextField();
        t3.setBounds(250, 150, 150, 30);
        t3.setEditable(true);
        background.add(t3);

        l4 = new JLabel("Email-Id:");
        l4.setBounds(80, 200, 150, 30);
        l4.setFont(new Font("Arial", Font.BOLD, 20));
        l4.setForeground(Color.BLACK);
        background.add(l4);

        t4 = new JTextField();
        t4.setBounds(250, 200, 150, 30);
        t4.setEditable(true);
        background.add(t4);
        
        l5 = new JLabel("DOB : ");
        l5.setBounds(80, 250, 150, 30);
        l5.setFont(new Font("Arial", Font.BOLD, 20));
        l5.setForeground(Color.BLACK);
        background.add(l5);

        t5 = new JTextField();
        t5.setBounds(250, 250, 150, 30);
        t5.setEditable(true);
        background.add(t5);
        
        l6 = new JLabel("Blood-Type:");
        l6.setBounds(80, 300, 150, 30);
        l6.setFont(new Font("Arial", Font.BOLD, 20));
        l6.setForeground(Color.BLACK);
        background.add(l6);

        t6 = new JTextField();
        t6.setBounds(250, 300, 150, 30);
        t6.setEditable(true);
        background.add(t6);
        
        l7 = new JLabel("Hospital Name:");
        l7.setBounds(80, 350, 150, 30);
        l7.setFont(new Font("Arial", Font.BOLD, 20));
        l7.setForeground(Color.BLACK);
        background.add(l7);

        t7 = new JTextField();
        t7.setBounds(250, 350, 150, 30);
        t7.setEditable(true);
        background.add(t7);
        
        l8 = new JLabel("Specialization:");
        l8.setBounds(80, 400, 150, 30);
        l8.setFont(new Font("Arial", Font.BOLD, 20));
        l8.setForeground(Color.BLACK);
        background.add(l8);

        t8 = new JTextField();
        t8.setBounds(250, 400, 150, 30);
        t8.setEditable(true);
        background.add(t8);

        // Load data from DB
        try {
            DBConnection obj = new DBConnection();
            String q = "SELECT * FROM doctor WHERE username = '" + username + "'";
            ResultSet rs = obj.st.executeQuery(q);

            if (rs.next()) {
                System.out.println("Fetched username: " + rs.getString("username"));
                t1.setText(rs.getString("Name")); 
                t2.setText(rs.getString("City"));
                t3.setText(rs.getString("Phone"));
                t4.setText(rs.getString("Email"));
                t5.setText(rs.getString("DOB"));
                t6.setText(rs.getString("BloodType"));
                t7.setText(rs.getString("HospitaName"));
                t8.setText(rs.getString("Specialization"));
            } else {
                System.out.println("No match found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Buttons
        JButton save = new JButton("Save");
        save.setBounds(300, 400, 100, 30);
        background.add(save);

        JButton back = new JButton("Back");
        back.setBounds(450, 400, 100, 30);
        background.add(back);

        // Save button action
        save.addActionListener(e -> {
            try {
                DBConnection obj = new DBConnection();
                String q = "UPDATE doctor SET name='" + t1.getText() +
                           "', city='" + t2.getText() +
                           "', phone='" + t3.getText() +
                           "', email='" + t4.getText() +
                            "', dob='" + t5.getText() +
                            "', bloodtype='" + t6.getText() +
                            "', hospitaname='" + t7.getText() +
                            "', specialization='" + t8.getText() +
                           "' WHERE username='" + username + "'";
                obj.st.executeUpdate(q);
                JOptionPane.showMessageDialog(null, "Profile Updated!");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Back button action
        back.addActionListener(e -> {
            parent.setVisible(true);
            dispose();
        });

        add(background);
        setVisible(true);
    }
}
