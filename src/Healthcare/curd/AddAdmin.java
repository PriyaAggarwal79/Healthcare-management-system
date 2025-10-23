package Healthcare.curd;

import Healthcare.Login.DBConnection;
import Healthcare.homepage.AdminHomePage;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddAdmin extends JFrame
{
    JLabel welcomeLabel, l1, l2, l3, l4,l5;
    JTextField t1, t2, t3, t4,t5;
    int admin_id=103,user=3;
    
    
    public AddAdmin(AdminHomePage parent)
    {
        
        setTitle("Register New Admin");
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

        welcomeLabel = new JLabel("Register new Admin");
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

        l2 = new JLabel("City:");
        l2.setBounds(80, 100, 150, 30);
        l2.setFont(new Font("Arial", Font.BOLD, 20));
        l2.setForeground(Color.BLACK);
        background.add(l2);

        t2 = new JTextField();
        t2.setBounds(250, 100, 150, 30);
        background.add(t2);

        l3 = new JLabel("Phone no.:");
        l3.setBounds(80, 150, 150, 30);
        l3.setFont(new Font("Arial", Font.BOLD, 20));
        l3.setForeground(Color.BLACK);
        background.add(l3);

        t3 = new JTextField();
        t3.setBounds(250, 150, 150, 30);
        background.add(t3);

        l4 = new JLabel("Email-Id:");
        l4.setBounds(80, 200, 150, 30);
        l4.setFont(new Font("Arial", Font.BOLD, 20));
        l4.setForeground(Color.BLACK);
        background.add(l4);

        t4 = new JTextField();
        t4.setBounds(250, 200, 150, 30);
        background.add(t4);
        
        l5 = new JLabel("Password:");
        l5.setBounds(80, 250, 150, 30);
        l5.setFont(new Font("Arial", Font.BOLD, 20));
        l5.setForeground(Color.BLACK);
        background.add(l5);

        t5 = new JTextField();
        t5.setBounds(250, 250, 150, 30);
        background.add(t5);
        
        // Buttons
        JButton save = new JButton("Save");
        save.setBounds(250, 400, 100, 30);
        background.add(save);

        JButton back = new JButton("Back");
        back.setBounds(450, 400, 100, 30);
        background.add(back);

        // Save button action
        save.addActionListener(e -> {
            try {
                DBConnection obj = new DBConnection();
                String q = "insert into admin(admin_id,username,name,phone,city,email,password) values"
                        + "(?,?,?,?,?,?,?)";
                PreparedStatement ps = obj.con.prepareStatement(q);
                
                 ps.setString(1, String.valueOf(admin_id));
                 ps.setString(2, "admin" + user);    
                 ps.setString(3, t1.getText());        
                 ps.setString(4, t3.getText());       
                 ps.setString(5, t2.getText());        
                 ps.setString(6, t4.getText());       
                 ps.setString(7, t5.getText()); 
                
                 ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "New Admin Registered!");
                
                admin_id++;
                user++;
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Back button action
        back.addActionListener(e -> {
            this.setVisible(false);
              parent.setVisible(true);
            dispose();
        });

        add(background);
        setVisible(true);
    
    }
    
}
