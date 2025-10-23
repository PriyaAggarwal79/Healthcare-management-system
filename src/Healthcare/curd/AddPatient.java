package Healthcare.curd;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import Healthcare.Login.*;
import Healthcare.homepage.*;

public class AddPatient extends JFrame
{
    JLabel welcomeLabel,l1,l2,l3,l4,l5,l6,l7;
    JTextField t1,t2,t3,t4,t5,t6,t7;
    int p_id;
    
    public AddPatient(String role,String name,String username,String password)
    {
        setTitle("New Patient registeration");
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
        l5.setBounds(450, 50, 150, 30);
        l5.setFont(new Font("Arial", Font.BOLD, 20));
        l5.setForeground(Color.BLACK);
        background.add(l5);
        
        t5 = new JTextField();
        t5.setBounds(600, 50, 150, 40);
        background.add(t5);
        t5.setEditable(true);
        
        l6 = new JLabel("Password : ");
        l6.setBounds(450, 100, 150, 30);
        l6.setFont(new Font("Arial", Font.BOLD, 20));
        l6.setForeground(Color.BLACK);
        background.add(l6);
        
        t6 = new JTextField();
        t6.setBounds(600, 100, 150, 40);
        background.add(t6);
        t6.setEditable(true);
        
        l7 = new JLabel("Blood type : ");
        l7.setBounds(450, 150, 150, 30);
        l7.setFont(new Font("Arial", Font.BOLD, 20));
        l7.setForeground(Color.BLACK);
        background.add(l7);
        
        t7 = new JTextField();
        t7.setBounds(600, 150, 150, 40);
        background.add(t7);
        t7.setEditable(true);
        
        JButton save = new JButton("Save");
        save.setBounds(250, 500, 100, 30);
        background.add(save);
        
        save.addActionListener(e -> {
     try {
    DBConnection obj = new DBConnection();
     // Before assigning to p_id
    try {
   
    ResultSet rs = obj.st.executeQuery("SELECT MAX(p_id) FROM patient");
    if (rs.next()) {
        p_id = rs.getInt(1) + 1;
    }
    } catch (Exception ex) {
    ex.printStackTrace();
    }

    
    String q = "INSERT INTO patient(p_id, username, name, dob, phone, city, email, password,bloodtype) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?,?,?)";
    PreparedStatement ps = obj.con.prepareStatement(q);
    ps.setString(1, String.valueOf(p_id));
    ps.setString(2, "p" + p_id);
    ps.setString(3, t1.getText());
    ps.setString(4, t2.getText());
    ps.setString(5, t3.getText());
    ps.setString(6, t4.getText());
    ps.setString(7, t5.getText());
    ps.setString(8, t6.getText());
    ps.setString(9, t7.getText());
    
    ps.executeUpdate();
    
    Statement stmt = obj.con.createStatement();


    //  Create patient-specific table
    String patientTable = "p" + p_id;
    String createTableQuery = "CREATE TABLE " + patientTable + " ("
        + "DieasesName VARCHAR(100), "
        + "CurrentStatus VARCHAR(100), "
        + "PreviousStatus VARCHAR(100), "
        + "Treatment VARCHAR(100), "
        + "Medicine VARCHAR(100), "
        + "DoctorName VARCHAR(100), "
        + "D_Id VARCHAR(6), "
        + "CheckUpDate DATE"
        + ")";
    
  
stmt.executeUpdate(createTableQuery);

    JOptionPane.showMessageDialog(null, "New Patient Registered!");
    
    p_id++;
    
    if(t1.getText().isEmpty()||t2.getText().isEmpty()||t3.getText().isEmpty()||t4.getText().isEmpty()||t5.getText().isEmpty()
            ||t6.getText().isEmpty()||t7.getText().isEmpty()){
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
