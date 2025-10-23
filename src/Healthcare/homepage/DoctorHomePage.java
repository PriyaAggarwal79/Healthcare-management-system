package Healthcare.homepage;

import Healthcare.Login.*;
import Healthcare.curd.*;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class DoctorHomePage extends JFrame implements ActionListener {

    JLabel welcomeLabel;
    String name, role, username, password;
    JButton[] buttons = new JButton[20];
    JMenuBar menuBar;
    JMenu profileMenu, passwordMenu;
    JMenuItem viewProfileItem, editProfileItem, changePasswordItem;

    public DoctorHomePage(String role, String name, String username, String password) {
        this.role = role;
        this.username = username;
        this.password = password;
        this.name = getDoctorName(username);

        setTitle("Doctor Home Page");
        setSize(800, 500);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        // Menu bar
        menuBar = new JMenuBar();

        // Profile Menu
        profileMenu = new JMenu("Hi, " + this.name);
        viewProfileItem = new JMenuItem("View Profile");
        editProfileItem = new JMenuItem("Edit Profile");
        viewProfileItem.addActionListener(this);
        editProfileItem.addActionListener(this);
        profileMenu.add(viewProfileItem);
        profileMenu.add(editProfileItem);
        menuBar.add(profileMenu);

        // Settings Menu
        passwordMenu = new JMenu("Settings");
        changePasswordItem = new JMenuItem("Change Password");
        changePasswordItem.addActionListener(this);
        passwordMenu.add(changePasswordItem);
        menuBar.add(passwordMenu);

        setJMenuBar(menuBar);

        // Background and welcome message
        JLabel background = new JLabel();
        background.setLayout(null);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("img/beat.jpg"));
        Image scaledImg = img.getImage().getScaledInstance(800, 500, Image.SCALE_SMOOTH);
        background.setIcon(new ImageIcon(scaledImg));

        welcomeLabel = new JLabel("Welcome to Doctor Dashboard");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setForeground(Color.BLACK);
        welcomeLabel.setBounds(10, 0, 400, 50);
        background.add(welcomeLabel);

        add(background);

        // Button grid
        JPanel centerPanel = new JPanel(new GridLayout(6, 3, 8, 8));
        String[] buttonLabels = {
            "Add Patient", "Add Receptionist",
            "Update Doctor Details", "Update Receptionist Details",
            "Show All Doctors", "Show All Patients",
            "Show Receptionists", "Show Patient Health Details"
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

        // Footer panel with logout
        JPanel footer = new JPanel();
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> {
            new Login();
            setVisible(false);
        });
        footer.add(logoutButton);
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
            return field.getText().trim();
        }
        return null;
    }

    private String getDoctorName(String username) {
        String fetchedName = username; // fallback
        try {
            DBConnection obj = new DBConnection();
            String q = "SELECT name FROM doctor WHERE username = '" + username + "'";
            ResultSet rs = obj.st.executeQuery(q);
            if (rs.next()) {
                fetchedName = rs.getString("name");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching doctor name: " + e.getMessage());
            e.printStackTrace();
        }
        return fetchedName;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == buttons[0]) {
            new AddPatient(role, name, username, password);
        } else if (source == buttons[1]) {
            new AddReceptionist(role, name, username, password);
        } else if (source == buttons[2]) {
            String doctorId = promptForInput("Enter Doctor ID:", "Update Doctor Details");
            if (doctorId != null) new UpdateDoctorDetails(role, name, username, password, doctorId);
        } else if (source == buttons[3]) {
            String recepId = promptForInput("Enter Receptionist ID:", "Update Receptionist Details");
            if (recepId != null) new UpdateReceptionistDetails(role, name, username, password, recepId);
        } else if (source == buttons[4]) {
            new ShowAllDoctors(role, name, username, password);
        } else if (source == buttons[5]) {
            new ShowAllPatients(role, name, username, password);
        } else if (source == buttons[6]) {
            new ShowReceptionists(role, name, username, password);
        } else if (source == buttons[7]) {
            String pUsername = promptForInput("Enter Patient Username:", "Patient Health Details");
            if (pUsername != null) new ShowPatientHealthDetails(role, name, username, password, pUsername, true);
        } else if (source == viewProfileItem) {
            new ViewDoctorProfile(username, password, this);
        } else if (source == editProfileItem) {
            new EditDoctorProfile(username, password, this);
        } else if (source == changePasswordItem) {
            new ChangePassword("doctor", name, username, password);
        }

        // Hide only for main navigation actions
        if (
            source == buttons[0] || source == buttons[1] || source == buttons[2] ||
            source == buttons[3] || source == buttons[4] || source == buttons[5] ||
            source == buttons[6] || source == buttons[7]
        ) {
            setVisible(false);
        }
    }
}
