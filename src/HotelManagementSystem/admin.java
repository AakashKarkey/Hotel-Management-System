package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class admin extends JFrame implements ActionListener {

    JButton add_Employee, add_Room, add_Drivers, delete_Drivers, delete_Employee, logout, back;

    admin() {
        add_Employee = new JButton("");
        add_Employee.setBounds(200, 30, 200, 200);
        ImageIcon Imageicon = new ImageIcon(ClassLoader.getSystemResource("icon/addemployee.png"));
        add_Employee.setIcon(Imageicon);
        add_Employee.addActionListener(this);
        add(add_Employee);

        add_Room = new JButton("");
        add_Room.setBounds(550, 30, 200, 200);
        Imageicon = new ImageIcon(ClassLoader.getSystemResource("icon/addroom.png"));
        add_Room.setIcon(Imageicon);
        add_Room.addActionListener(this);
        add(add_Room);

        add_Drivers = new JButton("");
        add_Drivers.setBounds(900, 30, 200, 200);
        Imageicon = new ImageIcon(ClassLoader.getSystemResource("icon/adddriver.png"));
        add_Drivers.setIcon(Imageicon);
        add_Drivers.addActionListener(this);
        add(add_Drivers);

        delete_Drivers = new JButton("");
        delete_Drivers.setBounds(380, 300, 200, 200);
        Imageicon = new ImageIcon(ClassLoader.getSystemResource("icon/deletedriver.png"));
        delete_Drivers.setIcon(Imageicon);
        delete_Drivers.addActionListener(this);
        add(delete_Drivers);

        delete_Employee = new JButton("");
        delete_Employee.setBounds(750, 300, 200, 200);
        Imageicon = new ImageIcon(ClassLoader.getSystemResource("icon/deleteemployee.png"));
        delete_Employee.setIcon(Imageicon);
        delete_Employee.addActionListener(this);
        add(delete_Employee);

        logout = new JButton("Logout");
        logout.setBounds(400, 600, 150, 40);
        logout.setBackground(new Color(245,74,5));
        logout.setForeground(Color.BLACK);
        logout.setFont(new Font("Tahoma", Font.BOLD, 15));
        logout.addActionListener(this);
        add(logout);

        back = new JButton("Back");
        back.setBounds(770, 600, 150, 40);
        back.setBackground(new Color(245,74,5));
        back.setForeground(Color.BLACK);
        back.setFont(new Font("Tahoma", Font.BOLD, 15));
        back.addActionListener(this);
        add(back);
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/sky.gif"));
        Image i1 = imageIcon.getImage().getScaledInstance(1366, 768, Image.SCALE_DEFAULT);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(0, 0, 1366, 768);
        add(label);

        setUndecorated(true);
        setLayout(null);
        setSize(1366, 768);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add_Employee) {
            new AddEmployee();
        } else if (e.getSource() == add_Room) {
            new AddRoom();
        } else if (e.getSource() == add_Drivers) {
            new addDriver();
        } else if (e.getSource() == delete_Drivers) {
            new DeleteDriver();
        } else if (e.getSource() == delete_Employee) {
            new DeleteEmployee();
        } else if (e.getSource() == logout) {
            System.exit(102);
        } else if (e.getSource() == back) {
            new Dashboard();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new admin();
    }
}
