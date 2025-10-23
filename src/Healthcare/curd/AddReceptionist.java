package Healthcare.curd;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import Healthcare.Login.*;
import Healthcare.homepage.*;

public class AddReceptionist extends JFrame
{
     JLabel welcomeLabel,l1,l2,l3,l4,l5,l6,l7,l8;
    JTextField t1,t2,t3,t4,t5,t6,t7,t8;
    int r_id;
 
   public AddReceptionist(String role,String name,String username,String password)
   {
        setTitle("New Receptionist registeration");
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

        welcomeLabel = new JLabel("Fill the details");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 30));
        welcomeLabel.setForeground(Color.BLACK);
        welcomeLabel.setBounds(20,0, 400, 50);
        background.add(welcomeLabel);
        
        l1 = new JLabel("Name : ");
        l1.setBounds(60, 50, 200, 30);
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        l1.setForeground(Color.BLACK);
        background.add(l1);
        
        t1 = new JTextField();
        t1.setBounds(300, 50, 200, 30);
        background.add(t1);
        t1.setEditable(true);
        
        l2 = new JLabel("DOB : ");
        l2.setBounds(60, 100, 200, 30);
        l2.setFont(new Font("Arial", Font.BOLD, 20));
        l2.setForeground(Color.BLACK);
        background.add(l2);
        
        t2 = new JTextField();
        t2.setBounds(300, 100, 200, 30);
        background.add(t2);
        t2.setEditable(true);
        
        l3 = new JLabel("Phone no. : ");
        l3.setBounds(60, 150, 200, 30);
        l3.setFont(new Font("Arial", Font.BOLD, 20));
        l3.setForeground(Color.BLACK);
        background.add(l3);
        
        
        t3 = new JTextField();
        t3.setBounds(300, 150, 200, 30);
        background.add(t3);
        t3.setEditable(true);
        
        l4 = new JLabel("City : ");
        l4.setBounds(60, 200, 200, 30);
        l4.setFont(new Font("Arial", Font.BOLD, 20));
        l4.setForeground(Color.BLACK);
        background.add(l4);
        
        t4 = new JTextField();
        t4.setBounds(300, 200, 200, 30);
        background.add(t4);
        t4.setEditable(true);
        
        l5 = new JLabel("Email : ");
        l5.setBounds(60, 250, 200, 30);
        l5.setFont(new Font("Arial", Font.BOLD, 20));
        l5.setForeground(Color.BLACK);
        background.add(l5);
        
        t5 = new JTextField();
        t5.setBounds(300, 250, 200, 30);
        background.add(t5);
        t5.setEditable(true);
        
        l6 = new JLabel("Hospital Name: ");
        l6.setBounds(60, 300, 200, 30);
        l6.setFont(new Font("Arial", Font.BOLD, 20));
        l6.setForeground(Color.BLACK);
        background.add(l6);
        
        t6 = new JTextField();
        t6.setBounds(300, 300, 200, 30);
        background.add(t6);
        t6.setEditable(true);
        
        l7 = new JLabel("Blood type : ");
        l7.setBounds(60, 350, 200, 30);
        l7.setFont(new Font("Arial", Font.BOLD, 20));
        l7.setForeground(Color.BLACK);
        background.add(l7);
        
        t7 = new JTextField();
        t7.setBounds(300, 350, 200, 30);
        background.add(t7);
        t7.setEditable(true);
        
        l8 = new JLabel("Password : ");
        l8.setBounds(60, 400, 200, 30);
        l8.setFont(new Font("Arial", Font.BOLD, 20));
        l8.setForeground(Color.BLACK);
        background.add(l8);
        
        t8 = new JTextField();
        t8.setBounds(300, 400, 200, 30);
        background.add(t8);
        t8.setEditable(true);
        
        JButton save = new JButton("Save");
        save.setBounds(250, 500, 100, 30);
        background.add(save);
        
        save.addActionListener(e -> {
     try {
    DBConnection obj = new DBConnection();
    
     try {
   
    ResultSet rs = obj.st.executeQuery("SELECT MAX(r_id) FROM receptionist");
    if (rs.next()) {
        r_id = rs.getInt(1) + 1;
    }
    } catch (Exception ex) {
    ex.printStackTrace();
    }
    
    String q = "INSERT INTO receptionist(r_id, username, name, dob, phone, city, email, HospitalName,bloodtype,password)"
            + " VALUES (?, ?, ?, ?, ?, ?, ?,?,?,?)";
    PreparedStatement ps = obj.con.prepareStatement(q);
    ps.setString(1, String.valueOf(r_id));
    ps.setString(2, "R" + r_id);
    ps.setString(3, t1.getText());
    ps.setString(4, t2.getText());
    ps.setString(5, t3.getText());
    ps.setString(6, t4.getText());
    ps.setString(7, t5.getText());
    ps.setString(8, t6.getText());
    ps.setString(9, t7.getText());
    ps.setString(10, t8.getText());
    
    ps.executeUpdate();

    JOptionPane.showMessageDialog(null, "New receptionist Registered!");
    
    r_id++;
    
    if(t1.getText().isEmpty()||t2.getText().isEmpty()||t3.getText().isEmpty()||t4.getText().isEmpty()||t5.getText().isEmpty()
            ||t6.getText().isEmpty()||t7.getText().isEmpty()||t8.getText().isEmpty()){
         JOptionPane.showMessageDialog(null, "Please fill all the details");
         return;
     }
    

}
     catch (Exception ex) {
    ex.printStackTrace();
}

        });


        JButton back = new JButton("Back");
        back.setBounds(450, 500, 100, 30);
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
