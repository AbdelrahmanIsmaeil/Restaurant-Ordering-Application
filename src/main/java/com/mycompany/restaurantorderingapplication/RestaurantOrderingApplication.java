package com.mycompany.restaurantorderingapplication;

import com.mycompany.restaurantorderingapplication.view.OrderPanel;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class RestaurantOrderingApplication {
import com.mycompany.restaurantorderingapplication.view.PaymentPanel;
import javax.swing.JFrame;

public class RestaurantOrderingApplication {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UIManager.put("ComboBox.selectionBackground", new java.awt.Color(24, 24, 24));
            UIManager.put("ComboBox.selectionForeground", new java.awt.Color(240, 240, 240));

            JFrame frame = new JFrame("Restaurant Ordering App");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new OrderPanel());
            frame.setSize(1080, 720);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
        JFrame frame = new JFrame("Restaurant Ordering Application");
        frame.add(new PaymentPanel());
        frame.setSize(1184, 820);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}