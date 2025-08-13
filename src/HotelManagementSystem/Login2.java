//package HotelManagementSystem;
//
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
//import java.sql.ResultSet;
//
//public class Login2 extends JFrame implements ActionListener {
//    JTextField textField1;
//    JPasswordField passwordField1;
//    JButton b1,b2;
//    Login2(){
//        JLabel label1 = new JLabel("Username");
//        label1.setBounds(40,20,100,30);
//        label1.setFont(new Font("Tahoma",Font.BOLD,16));
//        label1.setForeground(Color.BLACK);
//        add(label1);
//
//        JLabel label2 = new JLabel("Password");
//        label2.setBounds(40,70,100,30);
//        label2.setFont(new Font("Tahoma",Font.BOLD,16));
//        label2.setForeground(Color.BLACK);
//        add(label2);
//
//        textField1 = new JTextField();
//        textField1.setBounds(150,20,150,30);
//        textField1.setForeground(Color.WHITE);
//        textField1.setFont(new Font("Tahoma", Font.PLAIN,15));
//        textField1.setBackground(new Color(21, 144, 226));
//        add(textField1);
//
//        passwordField1 = new JPasswordField();
//        passwordField1.setBounds(150,70,150,30);
//        passwordField1.setForeground(Color.WHITE);
//        passwordField1.setBackground(new Color(21, 144, 226));
//        add(passwordField1);
//
//        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/Namastey.jpg"));
//        Image i1 = imageIcon.getImage().getScaledInstance(255,300,Image.SCALE_DEFAULT);
//        JLabel label = new JLabel(imageIcon);
//        label.setBounds(318,-30,255,300);
//        add(label);
//
//        b1 = new JButton("Login");
//        b1.setBounds(40,140,120,30);
//        b1.setFont(new Font("serif", Font.BOLD, 15));
//        b1.setBackground(Color.BLACK);
//        b1.setForeground(Color.WHITE);
//        b1.addActionListener(this);
//        add(b1);
//
//        b2 = new JButton("Cancel");
//        b2.setBounds(180,140,120,30);
//        b2.setFont(new Font("serif", Font.BOLD, 15));
//        b2.setBackground(Color.BLACK);
//        b2.setForeground(Color.WHITE);
//        b2.addActionListener(this);
//        add(b2);
//
//
//        getContentPane().setBackground(new Color(21, 144, 226));
//        setLayout(null);
//        setLocation(400,270);
//        setSize(600,300);
//        setVisible(true);
//
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource() == b1){
//            try {
//                Connect c = new Connect();
//                String user = textField1.getText();
//                String pass = passwordField1.getText();
//
//                String q = "select * from login2 where user_name = '"+user+"' and password = '"+pass+"'";
//                ResultSet resultSet = c.statement.executeQuery(q);
//                if (resultSet.next()){
//                    new admin();
//                    setVisible(false);
//                }else {
//                    JOptionPane.showMessageDialog(null,"Invalid");
//                }
//
//            }catch (Exception E){
//                E.printStackTrace();
//            }
//
//        }else {
//            new Dashboard();
//            setVisible(false);
//        }
//
//
//    }
//
//    public static void main(String[] args) {
//        new Login2();
//    }
//}

package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login2 extends JFrame implements ActionListener {
    JTextField textField1;
    JPasswordField passwordField1;
    JButton b1, b2;

    Login2() {
        JLabel label1 = new JLabel("USERNAME");
        label1.setBounds(450, 100, 300, 30);
        label1.setFont(new Font("Tahoma", Font.BOLD, 30));
        label1.setForeground(Color.WHITE);
        add(label1);

        JLabel label2= new JLabel("PASSWORD");
        label2.setBounds(450, 250, 300, 30);
        label2.setFont(new Font("Tahoma", Font.BOLD, 30));
        label2.setForeground(Color.WHITE);
        add(label2);

        textField1 = new JTextField();
        textField1.setBounds( 650,100, 200, 30);
        textField1.setForeground(Color.BLACK);
        textField1.setFont(new Font("Tahoma", Font.BOLD, 20));
        textField1.setBackground(Color.WHITE);
        add(textField1);

        passwordField1 = new JPasswordField();
        passwordField1.setBounds(650, 250, 200, 30);
        passwordField1.setForeground(Color.BLACK);
        passwordField1.setBackground(Color.WHITE);
        add(passwordField1);


        b1 = new JButton("Login");
        b1.setBounds(500, 370, 150, 50);
        b1.setFont(new Font("serif", Font.BOLD, 15));
        b1.setBackground(new Color(59, 89, 152));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        add(b1);

        b2 = new JButton("Cancel");
        b2.setBounds(700, 370, 150, 50);
        b2.setFont(new Font("serif", Font.BOLD, 15));
        b2.setBackground(new Color(59, 89, 152));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        add(b2);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/nepal flag.gif"));
        Image i1 = imageIcon.getImage().getScaledInstance(400, 500, Image.SCALE_DEFAULT);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(0, 0, 400, 500);
        add(label);

        ImageIcon himalayaIcon = new ImageIcon(ClassLoader.getSystemResource("icon/temple.png"));
        Image scaledHimalayaImage = himalayaIcon.getImage().getScaledInstance(600, 500, Image.SCALE_DEFAULT);
        JLabel himalayaLabel = new JLabel(new ImageIcon(scaledHimalayaImage));
        himalayaLabel.setBounds(400, 0, 600, 500);
        add(himalayaLabel);


        getContentPane().setBackground(new Color(135, 206, 235));
        setUndecorated(true);
        setLayout(null);
        setLocation(270, 150);
        setSize(1000, 500);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1){
            try {
                Connect c = new Connect();
                String user = textField1.getText();
                String pass = passwordField1.getText();

                String q = "select * from login2 where user_name = '"+user+"' and password = '"+pass+"'";
                ResultSet resultSet = c.statement.executeQuery(q);
                if (resultSet.next()){
                    new admin();
                    setVisible(false);
                }else {
                    JOptionPane.showMessageDialog(null,"Invalid");
                }

            }catch (Exception E){
                E.printStackTrace();
            }

        }else {
            new Dashboard();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Login2();
    }
}
