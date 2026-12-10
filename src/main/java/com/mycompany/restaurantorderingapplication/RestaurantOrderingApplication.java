package com.mycompany.restaurantorderingapplication;
import com.mycompany.restaurantorderingapplication.view.PaymentPanel;
import javax.swing.JFrame;

public class RestaurantOrderingApplication {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Restaurant Ordering Application");
        frame.add(new PaymentPanel());
        frame.setSize(1184, 820);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
