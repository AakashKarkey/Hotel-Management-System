package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JTextField textField1;
    JPasswordField passwordField1;
    JButton b1, b2;

    Login() {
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
        himalayaLabel.setBounds(400, 0, 600, 500);  // Ensure this label does not overlap with the flagLabel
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

                // Corrected SQL query with 'AND' instead of ','
                String q = "SELECT * FROM login WHERE username = ? AND password = ?";
                PreparedStatement statement = c.connection.prepareStatement(q);
                statement.setString(1, user);
                statement.setString(2, pass);
                ResultSet resultSet = statement.executeQuery();
                if (resultSet.next()){
                    new Dashboard();
                    setVisible(false);
                }else {
                    JOptionPane.showMessageDialog(null,"Invalid Login Details");
                }

            }catch (Exception E){
                E.printStackTrace();
            }

        }else {
            System.exit(102);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
