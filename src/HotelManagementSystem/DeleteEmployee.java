package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DeleteEmployee extends JFrame implements ActionListener {
    JComboBox<String> employeeComboBox;
    JButton delete, back;
    JTextField nameText, ageText, genderText, jobText, salaryText, phoneText, citizenshipText, emailText;

    public DeleteEmployee() {
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 490);
        panel.setBackground(new Color(135, 206, 235));
        panel.setLayout(null);
        add(panel);

        JLabel label = new JLabel("DELETE EMPLOYEE");
        label.setBounds(194, 10, 250, 22);
        label.setForeground(Color.BLACK);
        label.setFont(new Font("Tahoma", Font.BOLD, 22));
        panel.add(label);

        JLabel name = new JLabel("SELECT EMPLOYEE");
        name.setBounds(64, 50, 150, 22);
        name.setFont(new Font("Tahoma", Font.BOLD, 14));
        name.setForeground(Color.BLACK);
        panel.add(name);

        employeeComboBox = new JComboBox<>();
        employeeComboBox.setBounds(220, 50, 156, 20);
        employeeComboBox.setForeground(Color.BLACK);
        employeeComboBox.setFont(new Font("Tahoma", Font.BOLD, 14));
        employeeComboBox.setBackground(new Color(59, 89, 152));
        employeeComboBox.addActionListener(this);
        panel.add(employeeComboBox);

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

        JLabel jobLabel = new JLabel("JOB");
        jobLabel.setBounds(64, 210, 150, 22);
        jobLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        jobLabel.setForeground(Color.BLACK);
        panel.add(jobLabel);

        jobText = new JTextField();
        jobText.setBounds(220, 210, 156, 20);
        jobText.setEditable(false);
        panel.add(jobText);

        JLabel salaryLabel = new JLabel("SALARY");
        salaryLabel.setBounds(64, 250, 150, 22);
        salaryLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        salaryLabel.setForeground(Color.BLACK);
        panel.add(salaryLabel);

        salaryText = new JTextField();
        salaryText.setBounds(220, 250, 156, 20);
        salaryText.setEditable(false);
        panel.add(salaryText);

        JLabel phoneLabel = new JLabel("PHONE");
        phoneLabel.setBounds(64, 290, 150, 22);
        phoneLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        phoneLabel.setForeground(Color.BLACK);
        panel.add(phoneLabel);

        phoneText = new JTextField();
        phoneText.setBounds(220, 290, 156, 20);
        phoneText.setEditable(false);
        panel.add(phoneText);

        JLabel citizenshipLabel = new JLabel("CITIZENSHIP");
        citizenshipLabel.setBounds(64, 330, 150, 22);
        citizenshipLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        citizenshipLabel.setForeground(Color.BLACK);
        panel.add(citizenshipLabel);

        citizenshipText = new JTextField();
        citizenshipText.setBounds(220, 330, 156, 20);
        citizenshipText.setEditable(false);
        panel.add(citizenshipText);

        JLabel emailLabel = new JLabel("EMAIL");
        emailLabel.setBounds(64, 370, 150, 22);
        emailLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        emailLabel.setForeground(Color.BLACK);
        panel.add(emailLabel);

        emailText = new JTextField();
        emailText.setBounds(220, 370, 156, 20);
        emailText.setEditable(false);
        panel.add(emailText);

        delete = new JButton("DELETE");
        delete.setBounds(64, 410, 111, 33);
        delete.setBackground(new Color(59, 89, 152));
        delete.setForeground(Color.WHITE);
        delete.addActionListener(this);
        panel.add(delete);

        back = new JButton("BACK");
        back.setBounds(198, 410, 111, 33);
        back.setBackground(new Color(59, 89, 152));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/employee.jpeg"));
        Image image = imageIcon.getImage().getScaledInstance(550, 500, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label1 = new JLabel(imageIcon1);
        label1.setBounds(430, 0, 550, 500);
        panel.add(label1);

        loadEmployeeNames();

        setUndecorated(true);
        setLocation(300, 100);
        setLayout(null);
        setSize(900, 500);
        setVisible(true);
    }

    private void loadEmployeeNames() {
        try {
            Connect c = new Connect();
            String q = "select name from employee";
            ResultSet rs = c.statement.executeQuery(q);

            while (rs.next()) {
                employeeComboBox.addItem(rs.getString("name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void displayEmployeeDetails(String employeeName) {
        try {
            Connect c = new Connect();
            String q = "select * from employee where name = '" + employeeName + "'";
            ResultSet rs = c.statement.executeQuery(q);

            if (rs.next()) {
                nameText.setText(rs.getString("name"));
                ageText.setText(rs.getString("age"));
                genderText.setText(rs.getString("gender"));
                jobText.setText(rs.getString("job"));
                salaryText.setText(rs.getString("salary"));
                phoneText.setText(rs.getString("phone"));
                citizenshipText.setText(rs.getString("citizenship"));
                emailText.setText(rs.getString("email"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == delete) {
            String name = (String) employeeComboBox.getSelectedItem();

            try {
                Connect c = new Connect();
                String q = "delete from employee where name = '" + name + "'";
                int result = c.statement.executeUpdate(q);

                if (result > 0) {
                    JOptionPane.showMessageDialog(null, "Employee Deleted");
                    employeeComboBox.removeItem(name); // Remove deleted employee from ComboBox
                    clearEmployeeDetails(); // Clear details after deletion
                } else {
                    JOptionPane.showMessageDialog(null, "Employee Not Found");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == back) {
            setVisible(false);
        } else if (e.getSource() == employeeComboBox) {
            String selectedEmployee = (String) employeeComboBox.getSelectedItem();
            displayEmployeeDetails(selectedEmployee);
        }
    }

    private void clearEmployeeDetails() {
        nameText.setText("");
        ageText.setText("");
        genderText.setText("");
        jobText.setText("");
        salaryText.setText("");
        phoneText.setText("");
        citizenshipText.setText("");
        emailText.setText("");
    }

    public static void main(String[] args) {
        new DeleteEmployee();
    }
}
