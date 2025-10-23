package Healthcare.curd;

import Healthcare.Login.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import Healthcare.homepage.AdminHomePage;

public class UpdateAdmin extends JFrame
{
    JLabel welcomeLabel, l1, l2, l3, l4,l5;
    JTextField t1, t2, t3, t4,t5;
    
    public UpdateAdmin(String adminId, AdminHomePage parent)
    {
         setTitle("Update Admin Details");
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

        welcomeLabel = new JLabel("Update Admin Details");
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
        background.add(t1);
        t1.setEditable(true);

        l2 = new JLabel("City:");
        l2.setBounds(80, 100, 150, 30);
        l2.setFont(new Font("Arial", Font.BOLD, 20));
        l2.setForeground(Color.BLACK);
        background.add(l2);

        t2 = new JTextField();
        t2.setBounds(250, 100, 150, 30);
        background.add(t2);
        t2.setEditable(true);

        l3 = new JLabel("Phone no.:");
        l3.setBounds(80, 150, 150, 30);
        l3.setFont(new Font("Arial", Font.BOLD, 20));
        l3.setForeground(Color.BLACK);
        background.add(l3);

        t3 = new JTextField();
        t3.setBounds(250, 150, 150, 30);
        background.add(t3);
        t3.setEditable(true);

        l4 = new JLabel("Email-Id:");
        l4.setBounds(80, 200, 150, 30);
        l4.setFont(new Font("Arial", Font.BOLD, 20));
        l4.setForeground(Color.BLACK);
        background.add(l4);

        t4 = new JTextField();
        t4.setBounds(250, 200, 150, 30);
        background.add(t4);
        t4.setEditable(true);
        
        l5 = new JLabel("Password:");
        l5.setBounds(80, 250, 150, 30);
        l5.setFont(new Font("Arial", Font.BOLD, 20));
        l5.setForeground(Color.BLACK);
        background.add(l5);

        t5 = new JTextField();
        t5.setBounds(250, 250, 150, 30);
        background.add(t5);
        t5.setEditable(true);
        
        // Buttons
        JButton save = new JButton("Save");
        save.setBounds(250, 500, 100, 30);
        background.add(save);

        JButton back = new JButton("Back");
        back.setBounds(450,500, 100, 30);
        background.add(back);
        
         try {
            DBConnection obj = new DBConnection();
            String q = "SELECT * FROM admin WHERE admin_id = '" + adminId + "'";
            ResultSet rs = obj.st.executeQuery(q);
            
            boolean found = false;

            if (rs.next()) {
                 found = true;
                System.out.println("Fetched username: " + rs.getString("username"));
                t1.setText(rs.getString("name")); 
                t2.setText(rs.getString("city"));
                t3.setText(rs.getString("phone"));
                t4.setText(rs.getString("email"));
                t5.setText(rs.getString("password"));
            } else {
                JOptionPane.showMessageDialog(this, "Admin ID not found!");
                this.dispose(); // Close the frame if not found
                return;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }


        // Save button action
        save.addActionListener(e -> {
            try {
                DBConnection obj = new DBConnection();
                String q = "UPDATE admin SET name='" + t1.getText() +
                           "', city='" + t2.getText() +
                           "', phone='" + t3.getText() +
                           "', email='" + t4.getText() +
                            "', password='" + t5.getText() +
                           "' WHERE adminId='" + adminId+ "'";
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
