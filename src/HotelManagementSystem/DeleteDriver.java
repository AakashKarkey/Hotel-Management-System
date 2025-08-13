package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DeleteDriver extends JFrame implements ActionListener {
    JComboBox<String> driverComboBox;
    JButton delete, back;
    JTextField nameText, ageText, genderText, companyText, carNameText, availableText, locationText;

    public DeleteDriver() {
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 490);
        panel.setBackground(new Color(135, 206, 235));
        panel.setLayout(null);
        add(panel);

        JLabel label = new JLabel("DELETE DRIVER");
        label.setBounds(194, 10, 200, 22);
        label.setForeground(Color.BLACK);
        label.setFont(new Font("Tahoma", Font.BOLD, 22));
        panel.add(label);

        JLabel name = new JLabel("SELECT DRIVER");
        name.setBounds(64, 50, 150, 22);
        name.setFont(new Font("Tahoma", Font.BOLD, 14));
        name.setForeground(Color.BLACK);
        panel.add(name);

        driverComboBox = new JComboBox<>();
        driverComboBox.setBounds(220, 50, 156, 20);
        driverComboBox.setForeground(Color.BLACK);
        driverComboBox.setFont(new Font("Tahoma", Font.BOLD, 14));
        driverComboBox.setBackground(new Color(59, 89, 152));
        driverComboBox.addActionListener(this);
        panel.add(driverComboBox);

        JLabel nameLabel = new JLabel("NAME");
        nameLabel.setBounds(64, 90, 150, 22);
        nameLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        nameLabel.setForeground(Color.BLACK);
        panel.add(nameLabel);

        nameText = new JTextField();
        nameText.setBounds(220, 90, 156, 20);
        nameText.setEditable(false);
        panel.add(nameText);

        JLabel ageLabel = new JLabel("AGE");
        ageLabel.setBounds(64, 130, 150, 22);
        ageLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        ageLabel.setForeground(Color.BLACK);
        panel.add(ageLabel);

        ageText = new JTextField();
        ageText.setBounds(220, 130, 156, 20);
        ageText.setEditable(false);
        panel.add(ageText);

        JLabel genderLabel = new JLabel("GENDER");
        genderLabel.setBounds(64, 170, 150, 22);
        genderLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        genderLabel.setForeground(Color.BLACK);
        panel.add(genderLabel);

        genderText = new JTextField();
        genderText.setBounds(220, 170, 156, 20);
        genderText.setEditable(false);
        panel.add(genderText);

        JLabel companyLabel = new JLabel("COMPANY");
        companyLabel.setBounds(64, 210, 150, 22);
        companyLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        companyLabel.setForeground(Color.BLACK);
        panel.add(companyLabel);

        companyText = new JTextField();
        companyText.setBounds(220, 210, 156, 20);
        companyText.setEditable(false);
        panel.add(companyText);

        JLabel carNameLabel = new JLabel("CAR NAME");
        carNameLabel.setBounds(64, 250, 150, 22);
        carNameLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        carNameLabel.setForeground(Color.BLACK);
        panel.add(carNameLabel);

        carNameText = new JTextField();
        carNameText.setBounds(220, 250, 156, 20);
        carNameText.setEditable(false);
        panel.add(carNameText);

        JLabel availableLabel = new JLabel("AVAILABLE");
        availableLabel.setBounds(64, 290, 150, 22);
        availableLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        availableLabel.setForeground(Color.BLACK);
        panel.add(availableLabel);

        availableText = new JTextField();
        availableText.setBounds(220, 290, 156, 20);
        availableText.setEditable(false);
        panel.add(availableText);

        JLabel locationLabel = new JLabel("LOCATION");
        locationLabel.setBounds(64, 330, 150, 22);
        locationLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        locationLabel.setForeground(Color.BLACK);
        panel.add(locationLabel);

        locationText = new JTextField();
        locationText.setBounds(220, 330, 156, 20);
        locationText.setEditable(false);
        panel.add(locationText);

        delete = new JButton("DELETE");
        delete.setBounds(64, 370, 111, 33);
        delete.setBackground(new Color(59, 89, 152));
        delete.setForeground(Color.WHITE);
        delete.addActionListener(this);
        panel.add(delete);

        back = new JButton("BACK");
        back.setBounds(198, 370, 111, 33);
        back.setBackground(new Color(59, 89, 152));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/driver1.jpeg"));
        Image image = imageIcon.getImage().getScaledInstance(550, 500, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label1 = new JLabel(imageIcon1);
        label1.setBounds(380, 0, 550, 500);
        panel.add(label1);

        loadDriverNames();

        setUndecorated(true);
        setLocation(300, 100);
        setLayout(null);
        setSize(900, 500);
        setVisible(true);
    }

    private void loadDriverNames() {
        try {
            Connect c = new Connect();
            String q = "select name from driver";
            ResultSet rs = c.statement.executeQuery(q);

            while (rs.next()) {
                driverComboBox.addItem(rs.getString("name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading driver names", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displayDriverDetails(String driverName) {
        try {
            Connect c = new Connect();
            String q = "select * from driver where name = '" + driverName + "'";
            ResultSet rs = c.statement.executeQuery(q);

            if (rs.next()) {
                nameText.setText(rs.getString("name"));
                ageText.setText(rs.getString("age"));
                genderText.setText(rs.getString("gender"));
                companyText.setText(rs.getString("company")); // Correct column name
                carNameText.setText(rs.getString("carname")); // Correct column name
                availableText.setText(rs.getString("available"));
                locationText.setText(rs.getString("location"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error displaying driver details", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == delete) {
            String name = (String) driverComboBox.getSelectedItem();
            if (name == null || name.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select a driver", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Connect c = new Connect();
                String q = "delete from driver where name = '" + name + "'";
                int result = c.statement.executeUpdate(q);

                if (result > 0) {
                    JOptionPane.showMessageDialog(null, "Driver Deleted");
                    driverComboBox.removeItem(name); // Remove deleted driver from ComboBox
                    clearDriverDetails(); // Clear details after deletion
                } else {
                    JOptionPane.showMessageDialog(null, "Driver Not Found");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error deleting driver", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == back) {
            setVisible(false);
        } else if (e.getSource() == driverComboBox) {
            String selectedDriver = (String) driverComboBox.getSelectedItem();
            displayDriverDetails(selectedDriver);
        }
    }

    private void clearDriverDetails() {
        nameText.setText("");
        ageText.setText("");
        genderText.setText("");
        companyText.setText("");
        carNameText.setText("");
        availableText.setText("");
        locationText.setText("");
    }

    public static void main(String[] args) {
        new DeleteDriver();
    }
}
