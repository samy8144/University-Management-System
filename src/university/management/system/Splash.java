package university.management.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame implements Runnable {

    Thread t;

    Splash() {

        // Load and scale image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/first.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1000, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);

        t = new Thread(this);
        t.start();

        setUndecorated(true); // removes title bar
        setVisible(true);
    }

    public void run() {
        try {
            Thread.sleep(7000); // 7 seconds delay
            setVisible(false);  // hide splash screen
            new Login();        // open login screen
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Splash frame = new Splash();

        // Expanding animation
        int x = 1;
        for (int i = 2; i <= 600; i += 4, x += 1) {
            frame.setLocation(600 - ((i + x) / 2), 350 - (i / 2));
            frame.setSize(i + 3 * x, i + x / 2);

            try {
                Thread.sleep(10);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
