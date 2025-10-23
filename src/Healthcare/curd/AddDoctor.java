package Healthcare.curd;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import Healthcare.Login.*;
import Healthcare.homepage.*;

public class AddDoctor extends JFrame
{
     JLabel welcomeLabel,l1,l2,l3,l4,l5,l6,l7,l8,l9;
    JTextField t1,t2,t3,t4,t5,t6,t7,t8,t9;
    int d_id;
    
    public AddDoctor(String role,String name,String username,String password)
    {
        setTitle("New Doctor registeration");
        setSize(1000, 600);
        setLocation(100,100);
        setLayout(null);
        setResizable(false);
        
        JLabel background = new JLabel();
        background.setBounds(0, 0, 1000, 600);
        background.setLayout(null);

        ImageIcon imge = new ImageIcon(ClassLoader.getSystemResource("img/admin1.jpg"));
        Image il = imge.getImage().getScaledInstance(1000, 600, Image.SCALE_SMOOTH);
        background.setIcon(new ImageIcon(il));

        welcomeLabel = new JLabel("Fill the details");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 30));
        welcomeLabel.setForeground(Color.BLACK);
        welcomeLabel.setBounds(20,0, 400, 50);
        background.add(welcomeLabel);
        
        l1 = new JLabel("Name : ");
        l1.setBounds(30, 50, 150, 30);
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        l1.setForeground(Color.BLACK);
        background.add(l1);
        
        t1 = new JTextField();
        t1.setBounds(200, 50, 150, 30);
        background.add(t1);
        t1.setEditable(true);
        
        l2 = new JLabel("DOB : ");
        l2.setBounds(30, 100, 150, 30);
        l2.setFont(new Font("Arial", Font.BOLD, 20));
        l2.setForeground(Color.BLACK);
        background.add(l2);
        
        t2 = new JTextField();
        t2.setBounds(200, 100, 150, 30);
        background.add(t2);
        t2.setEditable(true);
        
        l3 = new JLabel("Phone no. : ");
        l3.setBounds(30, 150, 150, 30);
        l3.setFont(new Font("Arial", Font.BOLD, 20));
        l3.setForeground(Color.BLACK);
        background.add(l3);
        
        
        t3 = new JTextField();
        t3.setBounds(200, 150, 150, 30);
        background.add(t3);
        t3.setEditable(true);
        
        l4 = new JLabel("City : ");
        l4.setBounds(30, 200, 150, 30);
        l4.setFont(new Font("Arial", Font.BOLD, 20));
        l4.setForeground(Color.BLACK);
        background.add(l4);
        
        t4 = new JTextField();
        t4.setBounds(200, 200, 150, 30);
        background.add(t4);
        t4.setEditable(true);
        
        l5 = new JLabel("Email : ");
        l5.setBounds(30, 250, 150, 30);
        l5.setFont(new Font("Arial", Font.BOLD, 20));
        l5.setForeground(Color.BLACK);
        background.add(l5);
        
        t5 = new JTextField();
        t5.setBounds(200, 250, 150, 30);
        background.add(t5);
        t5.setEditable(true);
        
        l7 = new JLabel("Specialization : ");
        l7.setBounds(400, 50, 150, 30);
        l7.setFont(new Font("Arial", Font.BOLD, 20));
        l7.setForeground(Color.BLACK);
        background.add(l7);
        
        t7 = new JTextField();
        t7.setBounds(600, 50, 150, 30);
        background.add(t7);
        t7.setEditable(true);
        
        l8 = new JLabel("Hospital Name: ");
        l8.setBounds(400, 100, 150, 30);
        l8.setFont(new Font("Arial", Font.BOLD, 20));
        l8.setForeground(Color.BLACK);
        background.add(l8);
        
        t8 = new JTextField();
        t8.setBounds(600, 100, 150, 30);
        background.add(t8);
        t8.setEditable(true);
        
        l9 = new JLabel("Blood type : ");
        l9.setBounds(400, 150, 150, 30);
        l9.setFont(new Font("Arial", Font.BOLD, 20));
        l9.setForeground(Color.BLACK);
        background.add(l9);
        
        t9 = new JTextField();
        t9.setBounds(600, 150, 150, 30);
        background.add(t9);
        t9.setEditable(true);
        
        l6 = new JLabel("Password : ");
        l6.setBounds(400, 200, 150, 30);
        l6.setFont(new Font("Arial", Font.BOLD, 20));
        l6.setForeground(Color.BLACK);
        background.add(l6);
        
        t6 = new JTextField();
        t6.setBounds(600, 200, 150, 30);
        background.add(t6);
        t6.setEditable(true);
        
        JButton save = new JButton("Save");
        save.setBounds(200, 500, 100, 30);
        background.add(save);
        
        save.addActionListener(e -> {
     try {
    DBConnection obj = new DBConnection();
     try {
   
    ResultSet rs = obj.st.executeQuery("SELECT MAX(d_id) FROM doctor");
    if (rs.next()) {
        d_id = rs.getInt(1) + 1;
    }
    } catch (Exception ex) {
    ex.printStackTrace();
    }
    
    String q = "INSERT INTO doctor(d_id, username, name, dob, phone, city, email, Specialization, HospitalName,bloodtype,password)"
            + " VALUES (?, ?, ?, ?, ?, ?, ?,?,?,?,?)";
    PreparedStatement ps = obj.con.prepareStatement(q);
    ps.setString(1, String.valueOf(d_id));
    ps.setString(2, "D" + d_id);
    ps.setString(3, t1.getText());
    ps.setString(4, t2.getText());
    ps.setString(5, t3.getText());
    ps.setString(6, t4.getText());
    ps.setString(7, t5.getText());
    ps.setString(8, t7.getText());
    ps.setString(9, t8.getText());
    ps.setString(10, t9.getText());
    ps.setString(11, t6.getText());
    
    ps.executeUpdate();

    JOptionPane.showMessageDialog(null, "New Doctor Registered!");
    
    d_id++;
    
    if(t1.getText().isEmpty()||t2.getText().isEmpty()||t3.getText().isEmpty()||t4.getText().isEmpty()||t5.getText().isEmpty()
            ||t6.getText().isEmpty()||t7.getText().isEmpty()||t8.getText().isEmpty()||t9.getText().isEmpty()){
         JOptionPane.showMessageDialog(null, "Please fill all the details");
         return;
     }

}
     catch (Exception ex) {
    ex.printStackTrace();
}

        });


        JButton back = new JButton("Back");
        back.setBounds(350, 500, 100, 30);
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
                default:
                    JOptionPane.showMessageDialog(this, "Unknown role");
            }
             
        });
        background.add(back);

        add(background);  
        setVisible(true);
    
        
    }
    
}
