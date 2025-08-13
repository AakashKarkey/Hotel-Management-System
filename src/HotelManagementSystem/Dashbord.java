package HotelManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Dashboard extends JFrame implements ActionListener {
    JButton add, rec;

    Dashboard() {
        super("HOTEL MANAGEMENT SYSTEM");


        ImageIcon recIcon = loadImageIcon("icon/Reception3.png", 200, 195);
        rec = new JButton("", recIcon);
        rec.setBounds(100, 150, 200, 195);
        rec.addActionListener(this);
        add(rec);

        ImageIcon addIcon = loadImageIcon("icon/admin.png", 200, 195);
        add = new JButton("", addIcon);
        add.setBounds(500, 150, 200, 195);
        add.addActionListener(this);
        add(add);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/hills.png"));
        Image i1 = imageIcon.getImage().getScaledInstance(800, 500, Image.SCALE_DEFAULT);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(0, 0, 800, 500);
        add(label);


        setUndecorated(true);
        setLayout(null);
        setSize(800, 500);
        setLocation(300, 100);
        setVisible(true);
    }

    private ImageIcon loadImageIcon(String path, int width, int height) {
        java.net.URL imgURL = getClass().getClassLoader().getResource(path);
        if (imgURL != null) {
            ImageIcon icon = new ImageIcon(imgURL);
            Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(img);
        } else {
            System.err.println("Couldn't find file: " + path);
            return null;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == rec) {
            new Reception();
            setVisible(false);
        } else {
            new Login2();
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}
