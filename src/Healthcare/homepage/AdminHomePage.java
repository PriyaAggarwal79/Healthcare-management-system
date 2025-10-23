package Healthcare.homepage;

import Healthcare.Login.*;
import Healthcare.curd.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminHomePage extends JFrame implements ActionListener {
    String name, role, username, password;
    JButton[] buttons = new JButton[20];
    JMenuBar menuBar;
    JMenu profileMenu, passwordMenu;
    JMenuItem viewProfileItem, editProfileItem, changePasswordItem;

    public AdminHomePage(String role, String name, String username, String password) {
        this.role = role;
        this.name = name;
        this.username = username;
        this.password = password;

        setTitle("Admin Home Page");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Menu bar setup
        menuBar = new JMenuBar();

        profileMenu = new JMenu("Hi, " + name);
        viewProfileItem = new JMenuItem("View Profile");
        editProfileItem = new JMenuItem("Edit Profile");
        profileMenu.add(viewProfileItem);
        profileMenu.add(editProfileItem);
        menuBar.add(profileMenu);

        passwordMenu = new JMenu("Settings");
        changePasswordItem = new JMenuItem("Change Password");
        passwordMenu.add(changePasswordItem);
        menuBar.add(passwordMenu);

        setJMenuBar(menuBar);

        viewProfileItem.addActionListener(this);
        editProfileItem.addActionListener(this);
        changePasswordItem.addActionListener(this);

        // Button panel
        JPanel centerPanel = new JPanel(new GridLayout(6, 3, 8, 8));
        String[] buttonLabels = {
            "Add Doctor", "Add Patient", "Add Receptionist", "Add Admin",
            "Update Doctor Details", "Update Patient Details",
            "Update Receptionist Details", "Update Admin Details",
            "Show All Doctors", "Show All Patients", "Show Receptionists",
            "Show All Admin", "Show Patient Health Details"
        };

        for (int i = 0; i < buttonLabels.length; i++) {
            buttons[i] = new JButton(buttonLabels[i]);
            buttons[i].setBackground(new Color(0, 123, 255));
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setFont(new Font("Segoe UI", Font.BOLD, 14));
            buttons[i].addActionListener(this);
            centerPanel.add(buttons[i]);
        }

        add(centerPanel, BorderLayout.CENTER);

        // Footer panel
        JPanel footer = new JPanel();
        JButton backButton = new JButton("Logout");
        backButton.addActionListener(e -> {
            new Login();
            setVisible(false);
        });
        footer.add(backButton);
        add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }

    private String promptForInput(String labelText, String title) {
        JTextField field = new JTextField();
        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(new JLabel(labelText));
        panel.add(field);
        int result = JOptionPane.showConfirmDialog(null, panel, title,
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            return field.getText();
        }
        return null;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == buttons[0]) {
            new AddDoctor(role,name,username,password);
        } 
        else if (source == buttons[1]) {
            new AddPatient(role,name,username,password);
        }
        else if (source == buttons[2]) {
            new AddReceptionist(role,name,username,password);
        }
        else if (source == buttons[3]) {
            new AddAdmin(this);
        } 
        else if (source == buttons[4]) {
        String doctorId = promptForInput("Enter Doctor ID:", "Update Doctor Details");
if (doctorId != null && !doctorId.trim().isEmpty()) {
    new UpdateDoctorDetails(role, name, username, password, doctorId);
}
        }
        else if (source == buttons[5]) {
            String patientId = promptForInput("Enter Patient ID:", "Update Patient Details");
            if (patientId != null) new UpdatePatientDetails(role, name, username, password,patientId);
        } 
        else if (source == buttons[6]) {
            String recepId = promptForInput("Enter Receptionist ID:", "Update Receptionist Details");
            if (recepId != null) new UpdateReceptionistDetails( role, name, username, password,recepId);
        } 
        else if (source == buttons[7]) {
            String adminId = promptForInput("Enter Admin ID:", "Update Admin Details");
            if (adminId != null) new UpdateAdmin(adminId,this);
        } 
        else if (source == buttons[8]) {
            new ShowAllDoctors(role, name, username, password);
        } 
        else if (source == buttons[9]) {
            new ShowAllPatients(role, name, username, password);
        }
        else if (source == buttons[10]) {
            new ShowReceptionists(role, name, username, password);
        } 
        else if (source == buttons[11]) {
            new ShowAllAdmin(name, username, password);
        }
        else if (source == buttons[12]) {
            String pUsername = promptForInput("Enter Patient Username:", "Patient Health Details");
            if (pUsername != null) new ShowPatientHealthDetails(role, name, username, password, pUsername,true);
        } 
        else if (source == viewProfileItem) {
            new ViewAdminProfile(username, password, this);
        } 
        else if (source == editProfileItem) {
            new EditAdminProfile(username, password, this);
        } 
        else if (source == changePasswordItem) {
            new ChangePassword("admin",name, username, password);
        }

        setVisible(false);
    }
}

 
