package Healthcare.Login;

import Healthcare.homepage.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class LoginPage extends JFrame implements ActionListener {
    
    JFrame f;
    JLabel l1, l2, l3, l4;
    JTextField tf;
    JPasswordField pf;
    JButton b1, b2;
    String role;

    public LoginPage(String role) {
        this.role = role.toLowerCase();

        f = new JFrame("Login Page - " + role);
        f.setBackground(Color.WHITE);
        f.setLayout(null);
        
        l1 = new JLabel();
        l1.setBounds(0, 0, 800, 500);
        l1.setLayout(null);
        
        ImageIcon imge = new ImageIcon(ClassLoader.getSystemResource("img/lp img.jpg"));
        Image il = imge.getImage().getScaledInstance(800, 500, Image.SCALE_SMOOTH);
        ImageIcon img1 = new ImageIcon(il);
        l1.setIcon(img1);
        f.add(l1);
        
        l2 = new JLabel("Login Page (" + role + ")");
        l2.setBounds(400, 30, 500, 50);
        l2.setFont(new Font("Arial", Font.BOLD, 40));
        l2.setForeground(Color.BLACK);
        l1.add(l2);
        
        l3 = new JLabel("Username : ");
        l3.setBounds(350, 120, 150, 30);
        l3.setFont(new Font("Arial", Font.BOLD, 20));
        l3.setForeground(Color.BLACK);
        l1.add(l3);
        
        l4 = new JLabel("Password : ");
        l4.setBounds(350, 170, 150, 30);
        l4.setFont(new Font("Arial", Font.BOLD, 20));
        l4.setForeground(Color.BLACK);
        l1.add(l4);
        
        tf = new JTextField();
        tf.setBounds(510, 120, 150, 40);
        l1.add(tf);
        
        pf = new JPasswordField();
        pf.setBounds(510, 170, 150, 40);
        l1.add(pf);
        
        b1 = new JButton("Login");
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.setBounds(350, 250, 150, 40);
        b1.addActionListener(this);
        l1.add(b1);
        
        b2 = new JButton("Back");
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.setBounds(550, 250, 150, 40);
        b2.addActionListener(this);
        l1.add(b2);
        
        f.setSize(800, 500);
        f.setLocation(300, 100);
        f.setVisible(true);
        f.setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            try {
                DBConnection obj = new DBConnection();
                String name = tf.getText();
                String pass = new String(pf.getPassword());

                String q = "select * from " + role + " where username='" + name + "' and password='" + pass + "'";
                ResultSet rs = obj.st.executeQuery(q);

                if (rs.next()) {
                    
                      String displayName = rs.getString("name");
                      String username = rs.getString("username");
                      String password = rs.getString("password");
                    f.setVisible(false);
                    switch (role) {
                        case "admin":
                            new AdminHomePage("admin", displayName, username, password);
                            break;
                        case "doctor":
                            new DoctorHomePage("doctor",displayName, username, password);
                            break;
                        case "patient":
                            new PatientHomePage("patient",displayName, username, password);
                            break;
                        case "receptionist":
                            new ReceptionistHomePage("receptionist",displayName, username, password);
                            break;
                        default:
                            JOptionPane.showMessageDialog(f, "Unknown role: " + role);
                            break;
                    }
                } else {
                    JOptionPane.showMessageDialog(f, "Invalid credentials!");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        if (e.getSource() == b2) {
            f.setVisible(false);
            new Login(); // go back to role selection
        }
    }

}
