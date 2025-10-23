package Healthcare.Login;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener {
    
    JFrame f;
    JLabel l1, l2, l3;
    JButton b1, b2, b3, b4;

    public Login() {
        f = new JFrame("Login Page");
        f.setBackground(Color.WHITE);
        f.setLayout(null);
        
        l1 = new JLabel();
        l1.setBounds(0, 0, 800, 570);
        l1.setLayout(null);
        
        ImageIcon imge = new ImageIcon(ClassLoader.getSystemResource("img/login img.jpg"));
        Image il = imge.getImage().getScaledInstance(800, 570, Image.SCALE_SMOOTH);
        ImageIcon img1 = new ImageIcon(il);
        l1.setIcon(img1);
        f.add(l1);
        
        l2 = new JLabel("Healthcare Data Management System");
        l2.setBounds(30, 20, 740, 80);
        l2.setFont(new Font("Arial", Font.BOLD, 30));
        l2.setForeground(Color.BLACK);
        l1.add(l2);
        
        l3 = new JLabel("Keep your all health records and helps to know your condition better");
        l3.setBounds(30, 70, 650, 80);
        l3.setFont(new Font("Arial", Font.BOLD, 16));
        l3.setForeground(Color.BLACK);
        l1.add(l3);
        
        b1 = new JButton("Doctor");
        b1.setBounds(50, 200, 150, 40);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.setActionCommand("doctor");
        b1.addActionListener(this);
        l1.add(b1);
        
        b2 = new JButton("Patient");
        b2.setBounds(220, 200, 150, 40);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.setActionCommand("patient");
        b2.addActionListener(this);
        l1.add(b2);
        
        b3 = new JButton("Receptionist");
        b3.setBounds(50, 250, 150, 40);
        b3.setBackground(Color.BLACK);
        b3.setForeground(Color.WHITE);
        b3.setActionCommand("receptionist");
        b3.addActionListener(this);
        l1.add(b3);
        
        b4 = new JButton("Admin");
        b4.setBounds(220, 250, 150, 40);
        b4.setBackground(Color.BLACK);
        b4.setForeground(Color.WHITE);
        b4.setActionCommand("admin");
        b4.addActionListener(this);
        l1.add(b4);
        
        f.setSize(800, 570);
        f.setLocation(300, 100);
        f.setVisible(true);
        f.setResizable(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String role = e.getActionCommand();  // get the role from button
        f.setVisible(false);
        new LoginPage(role);  // pass it to LoginPage
    }

    public static void main(String[] args) {
        new Login();
    }
}
