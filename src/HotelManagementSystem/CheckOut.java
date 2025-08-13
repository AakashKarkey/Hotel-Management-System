package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class CheckOut extends JFrame {
    CheckOut() {
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 790, 390);
        panel.setBackground(new Color(135, 206, 235));
        panel.setLayout(null);
        add(panel);

        JLabel label = new JLabel("Check-Out");
        label.setBounds(100, 20, 150, 30);
        label.setFont(new Font("Tahoma", Font.PLAIN, 20));
        label.setForeground(Color.BLACK);
        panel.add(label);

        JLabel UserId = new JLabel("Customer Id");
        UserId.setBounds(30, 80, 150, 30);
        UserId.setFont(new Font("Tahoma", Font.BOLD, 14));
        UserId.setForeground(Color.BLACK);
        panel.add(UserId);

        Choice Customer = new Choice();
        Customer.setBounds(200, 80, 150, 25);
        panel.add(Customer);

        JLabel roomNum = new JLabel("Room Number");
        roomNum.setBounds(30, 130, 150, 30);
        roomNum.setFont(new Font("Tahoma", Font.BOLD, 14));
        roomNum.setForeground(Color.BLACK);
        panel.add(roomNum);

        JLabel labelRoomnumber = new JLabel();
        labelRoomnumber.setBounds(200, 130, 150, 30);
        labelRoomnumber.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelRoomnumber.setForeground(Color.BLACK);
        panel.add(labelRoomnumber);

        JLabel checkintime = new JLabel("Check-In Time");
        checkintime.setBounds(30, 180, 150, 30);
        checkintime.setFont(new Font("Tahoma", Font.BOLD, 14));
        checkintime.setForeground(Color.BLACK);
        panel.add(checkintime);

        JLabel labelcheckintime = new JLabel();
        labelcheckintime.setBounds(200, 180, 200, 30);
        labelcheckintime.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelcheckintime.setForeground(Color.BLACK);
        panel.add(labelcheckintime);

        JLabel checkouttime = new JLabel("Check-Out Time");
        checkouttime.setBounds(30, 230, 150, 30);
        checkouttime.setFont(new Font("Tahoma", Font.BOLD, 14));
        checkouttime.setForeground(Color.BLACK);
        panel.add(checkouttime);

        Date date = new Date();
        JLabel labelcheckouttime = new JLabel("" + date);
        labelcheckouttime.setBounds(200, 230, 200, 30);
        labelcheckouttime.setFont(new Font("Tahoma", Font.BOLD, 14));
        labelcheckouttime.setForeground(Color.BLACK);
        panel.add(labelcheckouttime);

        try {
            Connect c = new Connect();
            ResultSet resultSet = c.statement.executeQuery("select * from customer");
            while (resultSet.next()) {
                Customer.add(resultSet.getString("number"));
            }
        } catch (Exception E) {
            E.printStackTrace();
        }

        JButton checkOut = new JButton("Check-Out");
        checkOut.setBounds(30, 300, 120, 30);
        checkOut.setForeground(Color.WHITE);
        checkOut.setBackground(new Color(59, 89, 152));
        panel.add(checkOut);
        checkOut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Connect cv = new Connect();
                    String customerId = Customer.getSelectedItem();
                    if (customerId == null || customerId.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please select a customer ID.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    cv.statement.executeUpdate("delete from customer where number = '" + customerId + "'");
                    cv.statement.executeUpdate("update room set availability = 'Available' where roomnumber = '" + labelRoomnumber.getText() + "'");
                    JOptionPane.showMessageDialog(null, "Check-Out Completed Successfully");
                    setVisible(false);
                } catch (Exception E) {
                    E.printStackTrace();
                    JOptionPane.showMessageDialog(null, "An error occurred during check-out.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton check = new JButton("Check");
        check.setBounds(300, 300, 120, 30);
        check.setForeground(Color.WHITE);
        check.setBackground(new Color(59, 89, 152));
        panel.add(check);
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String customerId = Customer.getSelectedItem();
                    if (customerId == null || customerId.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please select a customer ID.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    Connect c = new Connect();
                    ResultSet resultSet = c.statement.executeQuery("select * from customer where number = '" + customerId + "'");
                    if (resultSet.next()) {
                        labelRoomnumber.setText(resultSet.getString("room"));
                        labelcheckintime.setText(resultSet.getString("checkintime"));
                    } else {
                        JOptionPane.showMessageDialog(null, "No records found for the selected customer ID.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception E) {
                    E.printStackTrace();
                    JOptionPane.showMessageDialog(null, "An error occurred while fetching details.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton back = new JButton("Back");
        back.setBounds(170, 300, 120, 30);
        back.setForeground(Color.WHITE);
        back.setBackground(new Color(59, 89, 152));
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setLayout(null);
        setSize(800, 400);
        setLocation(300, 150);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CheckOut();
    }
}
