package Healthcare.curd;

import Healthcare.homepage.DoctorHomePage;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import Healthcare.Login.*;

public class ViewDoctorProfile extends JFrame
{
    JLabel welcomeLabel,l1,l2,l3,l4,l5,l6,l7,l8,l9,l10;
    JTextField t1,t2,t3,t4,t5,t6,t7,t8,t9,t10;
    
    public ViewDoctorProfile(String username,String password, DoctorHomePage parent)
    {
        setTitle("View Profile");
        setSize(800, 600);
        setLocation(300,100);
        setLayout(null);
        setResizable(false);
        
        JLabel background = new JLabel();
        background.setBounds(0, 0, 800, 600);
        background.setLayout(null);

        ImageIcon imge = new ImageIcon(ClassLoader.getSystemResource("img/admin1.jpg"));
        Image il = imge.getImage().getScaledInstance(800, 600, Image.SCALE_SMOOTH);
        background.setIcon(new ImageIcon(il));

        welcomeLabel = new JLabel("Profile Details");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 30));
        welcomeLabel.setForeground(Color.BLACK);
        welcomeLabel.setBounds(20,0, 400, 50);
        background.add(welcomeLabel);
        
        l1 = new JLabel("Username : ");
        l1.setBounds(30, 50, 150, 30);
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        l1.setForeground(Color.BLACK);
        background.add(l1);
        
        t1 = new JTextField();
        t1.setBounds(200, 50, 150, 30);
        background.add(t1);
        t1.setEditable(false);
        
        l2 = new JLabel("Admin Id : ");
        l2.setBounds(30, 100, 150, 30);
        l2.setFont(new Font("Arial", Font.BOLD, 20));
        l2.setForeground(Color.BLACK);
        background.add(l2);
        
        t2 = new JTextField();
        t2.setBounds(200, 100, 150, 30);
        background.add(t2);
        t2.setEditable(false);
        
        l3 = new JLabel("Name: ");
        l3.setBounds(30, 150, 150, 30);
        l3.setFont(new Font("Arial", Font.BOLD, 20));
        l3.setForeground(Color.BLACK);
        background.add(l3);
        
        
        t3 = new JTextField();
        t3.setBounds(200, 150, 150, 30);
        background.add(t3);
        t3.setEditable(false);
        
        l4 = new JLabel("Password : ");
        l4.setBounds(30, 200, 150, 30);
        l4.setFont(new Font("Arial", Font.BOLD, 20));
        l4.setForeground(Color.BLACK);
        background.add(l4);
        
        t4 = new JTextField();
        t4.setBounds(200, 200, 150, 30);
        background.add(t4);
        t4.setEditable(false);
        
        l5 = new JLabel("City : ");
        l5.setBounds(450, 50, 150, 30);
        l5.setFont(new Font("Arial", Font.BOLD, 20));
        l5.setForeground(Color.BLACK);
        background.add(l5);
        
        t5 = new JTextField();
        t5.setBounds(600, 50, 150, 40);
        background.add(t5);
        t5.setEditable(false);
        
        l6 = new JLabel("Phone no. : ");
        l6.setBounds(450, 100, 150, 30);
        l6.setFont(new Font("Arial", Font.BOLD, 20));
        l6.setForeground(Color.BLACK);
        background.add(l6);
        
        t6 = new JTextField();
        t6.setBounds(600, 100, 150, 40);
        background.add(t6);
        t6.setEditable(false);
        
        l7 = new JLabel("Email-Id : ");
        l7.setBounds(450, 150, 150, 30);
        l7.setFont(new Font("Arial", Font.BOLD, 20));
        l7.setForeground(Color.BLACK);
        background.add(l7);
        
        t7 = new JTextField();
        t7.setBounds(600, 150, 150, 40);
        background.add(t7);
        t7.setEditable(false);
        
        l8 = new JLabel("Blood-Type : ");
        l8.setBounds(450, 200, 150, 30);
        l8.setFont(new Font("Arial", Font.BOLD, 20));
        l8.setForeground(Color.BLACK);
        background.add(l8);
        
        t8 = new JTextField();
        t8.setBounds(600, 200, 150, 40);
        background.add(t8);
        t8.setEditable(false);
        
        l9 = new JLabel("Hospital Name : ");
        l9.setBounds(30, 250, 150, 30);
        l9.setFont(new Font("Arial", Font.BOLD, 20));
        l9.setForeground(Color.BLACK);
        background.add(l9);
        
        t9 = new JTextField();
        t9.setBounds(200, 250, 150, 40);
        background.add(t9);
        t9.setEditable(false);
        
        l10 = new JLabel("Specialization : ");
        l10.setBounds(450, 250, 150, 30);
        l10.setFont(new Font("Arial", Font.BOLD, 20));
        l10.setForeground(Color.BLACK);
        background.add(l10);
        
        t10 = new JTextField();
        t10.setBounds(600, 250, 150, 40);
        background.add(t10);
        t10.setEditable(false);

       try {
    DBConnection obj = new DBConnection();
    String q = "SELECT * FROM doctor WHERE username = '" + username+"'"  ;
    ResultSet rs = obj.st.executeQuery(q);

    if (rs.next()) {
        System.out.println("Fetched username: "+rs.getString("username"));
        t1.setText(rs.getString("username"));
        t2.setText(rs.getString("d_id"));
        t3.setText(rs.getString("Name"));
        t4.setText(rs.getString("Password")); 
        t5.setText(rs.getString("City"));
        t6.setText(rs.getString("Phone"));
        t7.setText(rs.getString("Email"));
        t8.setText(rs.getString("BloodType"));
        t9.setText(rs.getString("HospitalName"));
        t10.setText(rs.getString("Specialization"));
        } 
    else{
        System.out.println("No match found");
    }
    
        } catch (Exception e) {
                e.printStackTrace();
    }


        JButton back = new JButton("Back");
        back.setBounds(350, 500, 100, 30);
        back.addActionListener(e -> {
            parent.setVisible(true);
            dispose();
        });
        background.add(back);

        add(background);  
        setVisible(true);
    }
    
    
}
