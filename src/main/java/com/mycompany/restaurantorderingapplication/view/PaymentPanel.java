package com.mycompany.restaurantorderingapplication.view;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.border.EmptyBorder;

public class PaymentPanel extends JPanel {
    public PaymentPanel() {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.DARK_GRAY);
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBorder(
            new EmptyBorder(28, 48, 25, 40)
        );

        JLabel appName = new JLabel("Restaurant Ordering App");
        appName.setForeground(Color.WHITE);
        appName.setFont(new Font("Arial", Font.BOLD, 17));
        headerPanel.add(appName, BorderLayout.WEST);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());
        contentPanel.setBackground(Color.BLACK);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BorderLayout(0, 10));
        titlePanel.setBackground(Color.black);
        titlePanel.setBorder(
            new EmptyBorder(26, 48,10, 40)
        );
        
        JLabel title = new JLabel("Payment");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 38));
        JLabel description = new JLabel(
        "Enter the cash received to complete this order"
        );
        description.setForeground(Color.GRAY);
        description.setFont(new Font("Arial", Font.PLAIN, 13));

        titlePanel.add(title, BorderLayout.NORTH);
        titlePanel.add(description, BorderLayout.SOUTH);

        contentPanel.add(titlePanel, BorderLayout.NORTH);
        
        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }
}