package com.mycompany.restaurantorderingapplication;

import com.mycompany.restaurantorderingapplication.view.OrderPanel;
import com.mycompany.restaurantorderingapplication.view.PaymentPanel;

import com.mycompany.restaurantorderingapplication.view.ReceiptPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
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

            receiptPanel.setOnNewOrder(() -> {
                orderPanel.resetOrder();
                cards.show(container, "ORDER");
            });
            orderPanel.setOnReviewOrder(() -> {
                paymentPanel.setOrderData(
                        orderPanel.getOrderRows(),
                        orderPanel.getSubtotal(),
                        orderPanel.getPackagingFee());
                cards.show(container, "PAYMENT");
            });
            paymentPanel.setOnBack(() -> cards.show(container, "ORDER"));
            paymentPanel.setOnConfirmPayment(() -> {
                receiptPanel.setData(
                        "87042",
                        orderPanel.getOrderRows(),
                        orderPanel.getExtrasText(),
                        orderPanel.getOrderType(),
                        orderPanel.getSubtotal(),
                        orderPanel.getPackagingFee(),
                        paymentPanel.getPaidCash());
                cards.show(container, "RECEIPT");
            });

            container.add(orderPanel, "ORDER");
            container.add(paymentPanel, "PAYMENT");
            container.add(receiptPanel, "RECEIPT");

            JPanel root = new JPanel(new BorderLayout());
            root.add(container, BorderLayout.CENTER);

            JFrame frame = new JFrame("Restaurant Ordering App");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(root);
            frame.setSize(1184, 820);
            frame.setLocationRelativeTo(null);
            cards.show(container, "ORDER");
            frame.setVisible(true);
        });
    }
}