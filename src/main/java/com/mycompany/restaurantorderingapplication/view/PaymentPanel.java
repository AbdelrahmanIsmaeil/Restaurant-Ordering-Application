package com.mycompany.restaurantorderingapplication.view;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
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

        JPanel bodyPanel = new JPanel();

        bodyPanel.setLayout(new GridLayout(1, 2, 20, 0));

        JPanel cashPanel = new JPanel();
        JPanel summaryPanel = new JPanel();
        
        cashPanel.setBackground(new Color(35, 35, 35));
        cashPanel.setLayout(new BorderLayout());

        cashPanel.setBorder(
            new EmptyBorder(25, 25, 25, 25)
        );

        
        JPanel cashHeader = new JPanel(new BorderLayout(0, 5));
        cashHeader.setBackground(new Color(35, 35, 35));

        JLabel cashTitle = new JLabel("Cash Payment");
        cashTitle.setForeground(Color.WHITE);
        cashTitle.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel cashDescription = new JLabel(
            "Count the cash received before confirming."
        );
        cashDescription.setForeground(Color.GRAY);
        cashDescription.setFont(new Font("Arial", Font.PLAIN, 13));

        cashHeader.add(cashTitle, BorderLayout.NORTH);
        cashHeader.add(cashDescription, BorderLayout.SOUTH);

        cashPanel.add(cashHeader, BorderLayout.NORTH);

        JPanel amountDuePanel = new JPanel(new BorderLayout(0, 8));

        amountDuePanel.setBackground(new Color(45, 29, 18));
        amountDuePanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 110, 20)),
                new EmptyBorder(15, 18, 15, 18)
            )
        );

        JLabel dueLabel = new JLabel("AMOUNT DUE");
        dueLabel.setForeground(new Color(255, 110, 20));
        dueLabel.setFont(new Font("Arial", Font.BOLD, 12));

        JLabel dueValue = new JLabel("EGP 245.00");
        dueValue.setForeground(new Color(255, 110, 20));
        dueValue.setFont(new Font("Monospaced", Font.BOLD, 38));

        amountDuePanel.add(dueLabel, BorderLayout.NORTH);
        amountDuePanel.add(dueValue, BorderLayout.CENTER);

        cashPanel.add(amountDuePanel, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new BorderLayout(0, 8));
        
        inputPanel.setBackground(new Color(35, 35, 35));

        JLabel cashAmountLabel = new JLabel("Cash Amount");
        cashAmountLabel.setForeground(Color.LIGHT_GRAY);
        cashAmountLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JTextField cashInput = new JTextField();
        cashInput.setFont(new Font("Arial", Font.PLAIN, 16));
        cashInput.setBackground(new Color(50, 50, 50));
        cashInput.setForeground(Color.WHITE);
        cashInput.setCaretColor(Color.WHITE);

        inputPanel.add(cashAmountLabel, BorderLayout.NORTH);
        inputPanel.add(cashInput, BorderLayout.CENTER);

        bodyPanel.add(cashPanel);
        bodyPanel.add(summaryPanel);

        contentPanel.add(bodyPanel, BorderLayout.CENTER);
        
        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }
}