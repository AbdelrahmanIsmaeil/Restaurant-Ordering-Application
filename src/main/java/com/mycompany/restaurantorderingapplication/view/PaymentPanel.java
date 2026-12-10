package com.mycompany.restaurantorderingapplication.view;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class PaymentPanel extends JPanel {
    public PaymentPanel() {
        setLayout(new BorderLayout());
        JLabel title = new JLabel("Payment");
        add(title, BorderLayout.NORTH);
    }
}