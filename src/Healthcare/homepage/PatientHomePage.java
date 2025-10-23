package Healthcare.homepage;

import Healthcare.Login.*;
import Healthcare.curd.ChangePassword;
import Healthcare.curd.EditPatientProfile;
import Healthcare.curd.ShowPatientHealthDetails;
import Healthcare.curd.ViewPatientProfile;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class PatientHomePage extends JFrame implements ActionListener {

    String name, username, password,role;
    JMenuItem viewProfileItem, editProfileItem, changePasswordItem;
    JMenuBar menuBar;
    JMenu profileMenu, settingsMenu;

    public PatientHomePage(String role,String name, String username, String password) {
        this.username = username;
        this.password = password;
        this.name = getPatientName(username);
        this.role=role;

        setTitle("Patient Home Page");
        setSize(1000, 600);
        setLocation(200, 100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // MENU BAR
        menuBar = new JMenuBar();

        profileMenu = new JMenu("Hi, " + name);
        menuBar.add(profileMenu);

        settingsMenu = new JMenu("Settings");
        viewProfileItem = new JMenuItem("View Profile");
        editProfileItem = new JMenuItem("Edit Profile");
        changePasswordItem = new JMenuItem("Change Password");

        viewProfileItem.addActionListener(this);
        editProfileItem.addActionListener(this);
        changePasswordItem.addActionListener(this);

        settingsMenu.add(viewProfileItem);
        settingsMenu.add(editProfileItem);
        settingsMenu.add(changePasswordItem);
        menuBar.add(settingsMenu);

        setJMenuBar(menuBar);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel welcomeLabel = new JLabel("Welcome to Patient Dashboard", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 26));
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        mainPanel.add(welcomeLabel, BorderLayout.NORTH);

        // Show health details (custom panel in center)
        JPanel contentPanel = new JPanel(new BorderLayout());
        JLabel healthLabel = new JLabel("Your Health Details:", JLabel.CENTER);
        healthLabel.setFont(new Font("Arial", Font.BOLD, 20));
        healthLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        contentPanel.add(healthLabel, BorderLayout.NORTH);

        ShowPatientHealthDetails detailsPanel = new ShowPatientHealthDetails("patient", name, username, password, username, false);

        detailsPanel.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        detailsPanel.setVisible(false); // Hide its window
        contentPanel.add(detailsPanel.getContentPane(), BorderLayout.CENTER);

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // LOGOUT BUTTON
        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        logoutButton.setBackground(Color.RED);
        logoutButton.setForeground(Color.WHITE);
        logoutButton.addActionListener(e -> {
            new Login(); // return to login page
            dispose();   // close this frame
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        bottomPanel.add(logoutButton);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private String getPatientName(String username) {
        String name = username;
        try {
            DBConnection obj = new DBConnection();
            String q = "SELECT name FROM patient WHERE username = '" + username + "'";
            ResultSet rs = obj.st.executeQuery(q);
            if (rs.next()) {
                name = rs.getString("name");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return name;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == viewProfileItem) {
            this.setVisible(false);
            new ViewPatientProfile(username, password, this);
        } else if (e.getSource() == editProfileItem) {
            this.setVisible(false);
            new EditPatientProfile(username, password, this);
        } else if (e.getSource() == changePasswordItem) {
            this.setVisible(false);
            new ChangePassword("patient",name,username, password);
        }
    }
}
