package HotelManagementSystem;

import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.Player;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.InputStream;

public class Splash extends JFrame {

    public Splash() {
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setBounds(0, 0, 858, 680);
        add(layeredPane);


        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/cover.png"));
        JLabel label = new JLabel(imageIcon);
        label.setBounds(0, -2, 858, 680);
        layeredPane.add(label, JLayeredPane.DEFAULT_LAYER);


        JButton proceedButton = new JButton("START");
        proceedButton.setBounds(350, 600, 150, 40);
        proceedButton.setFont(new Font("Tahoma", Font.BOLD, 14));
        proceedButton.setBackground(new Color(59, 89, 152));
        proceedButton.setForeground(Color.WHITE);
        proceedButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Login();
                setVisible(false);
            }
        });

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                proceedButton.doClick();
            }
        });
        setFocusable(true);
        requestFocusInWindow();

        layeredPane.add(proceedButton, JLayeredPane.PALETTE_LAYER);

        JLabel flickerLabel = new JLabel("Hotel Management System");
        flickerLabel.setBounds(250, 30, 400, 50);
        flickerLabel.setForeground(Color.CYAN);
        flickerLabel.setFont(flickerLabel.getFont().deriveFont(30f));
        layeredPane.add(flickerLabel, JLayeredPane.PALETTE_LAYER);


        Timer timer = new Timer(500, new ActionListener() {
            private boolean visible = true;


            @Override
            public void actionPerformed(ActionEvent e) {
                visible = !visible;
                flickerLabel.setVisible(visible);
            }
        });
        timer.start();

        setUndecorated(true);
        setLayout(null);
        setLocation(300, 45);
        setSize(858, 680);
        setVisible(true);


       //new Thread(() -> playMusic("icon/song1.mp3")).start();

    }

    public void playMusic(String filePath) {
        try {
            InputStream musicStream = ClassLoader.getSystemResourceAsStream(filePath);
            if (musicStream != null) {
                Player player = new Player(musicStream);
                player.play();
            } else {
                System.out.println("File not found: " + filePath);
            }
        } catch (JavaLayerException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Splash();
    }
}
