package com.mycompany.restaurantorderingapplication;

import com.mycompany.restaurantorderingapplication.view.OrderPanel;
import com.mycompany.restaurantorderingapplication.view.PaymentPanel;
import com.mycompany.restaurantorderingapplication.view.ReceiptPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class RestaurantOrderingApplication {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UIManager.put("ComboBox.selectionBackground", new Color(24, 24, 24));
            UIManager.put("ComboBox.selectionForeground", new Color(240, 240, 240));

            CardLayout cards = new CardLayout();
            JPanel container = new JPanel(cards);

            OrderPanel orderPanel = new OrderPanel();
            PaymentPanel paymentPanel = new PaymentPanel();
            ReceiptPanel receiptPanel = new ReceiptPanel();

            receiptPanel.setOnNewOrder(() -> cards.show(container, "ORDER"));

            container.add(orderPanel, "ORDER");
            container.add(paymentPanel, "PAYMENT");
            container.add(receiptPanel, "RECEIPT");

            JPanel navBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
            navBar.setBackground(new Color(18, 18, 18));

            JButton bOrder = new JButton("Order");
            JButton bPay = new JButton("Payment");
            JButton bReceipt = new JButton("Receipt");

            bOrder.addActionListener(e -> cards.show(container, "ORDER"));
            bPay.addActionListener(e -> cards.show(container, "PAYMENT"));
            bReceipt.addActionListener(e -> cards.show(container, "RECEIPT"));

            navBar.add(bOrder);
            navBar.add(bPay);
            navBar.add(bReceipt);

            JPanel root = new JPanel(new BorderLayout());
            root.add(navBar, BorderLayout.NORTH);
            root.add(container, BorderLayout.CENTER);

            JFrame frame = new JFrame("Restaurant Ordering App");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(root);
            frame.setSize(1184, 820);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            cards.show(container, "RECEIPT");
        });
    }
}