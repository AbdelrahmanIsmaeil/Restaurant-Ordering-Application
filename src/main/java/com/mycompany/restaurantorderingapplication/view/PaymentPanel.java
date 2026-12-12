package com.mycompany.restaurantorderingapplication.view;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.Dimension;
import javax.swing.BoxLayout;
import java.awt.Component;

public class PaymentPanel extends JPanel {
    public PaymentPanel() {

        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(35, 35, 35));
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBorder(
                new EmptyBorder(28, 48, 25, 40));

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
                new EmptyBorder(26, 48, 10, 40));

        JLabel title = new JLabel("Payment");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 38));
        JLabel description = new JLabel(
                "Enter the cash received to complete this order");
        description.setForeground(Color.GRAY);
        description.setFont(new Font("Arial", Font.PLAIN, 13));

        titlePanel.add(title, BorderLayout.NORTH);
        titlePanel.add(description, BorderLayout.SOUTH);

        contentPanel.add(titlePanel, BorderLayout.NORTH);

        JPanel bodyPanel = new JPanel();

        bodyPanel.setLayout(new GridLayout(1, 2, 20, 0));
        bodyPanel.setBackground(Color.BLACK);

        bodyPanel.setBorder(
                new EmptyBorder(20, 48, 26, 40));

        JPanel cashPanel = new JPanel();
        JPanel summaryPanel = new JPanel();
        summaryPanel.setBackground(new Color(35, 35, 35));
        summaryPanel.setLayout(new BorderLayout(0, 14));
        summaryPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel summaryTitle = new JLabel("Order summary");
        summaryTitle.setForeground(Color.WHITE);
        summaryTitle.setFont(new Font("Arial", Font.BOLD, 22));

        DefaultTableModel summaryModel = new DefaultTableModel(new String[] { "ITEM", "QTY", "AMOUNT" }, 0);
        summaryModel.addRow(new Object[] { "Burger", 2, "EGP 200.00" });
        summaryModel.addRow(new Object[] { "Juice", 1, "EGP 25.00" });
        summaryModel.addRow(new Object[] { "Extra Sauce", 1, "EGP 10.00" });

        JTable summaryTable = new JTable(summaryModel);
        summaryTable.setBackground(new Color(35, 35, 35));
        summaryTable.setForeground(Color.WHITE);
        summaryTable.setGridColor(new Color(60, 60, 60));
        summaryTable.setRowHeight(30);
        summaryTable.setShowVerticalLines(false);
        summaryTable.setFocusable(false);
        summaryTable.getTableHeader().setBackground(new Color(35, 35, 35));
        summaryTable.getTableHeader().setForeground(Color.GRAY);

        JScrollPane summaryScroll = new JScrollPane(summaryTable);
        summaryScroll.getViewport().setBackground(new Color(35, 35, 35));
        summaryScroll.setBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(60, 60, 60)));

        JPanel totalsPanel = new JPanel(new GridLayout(3, 2, 8, 10));
        totalsPanel.setBackground(new Color(35, 35, 35));
        totalsPanel.setBorder(new EmptyBorder(12, 0, 0, 0));

        JLabel subKey = new JLabel("Subtotal");
        subKey.setForeground(Color.GRAY);
        subKey.setFont(new Font("Arial", Font.PLAIN, 13));
        JLabel subVal = new JLabel("EGP 235.00");
        subVal.setForeground(Color.WHITE);
        subVal.setFont(new Font("Monospaced", Font.BOLD, 13));
        subVal.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel pkgKey = new JLabel("Packaging fee");
        pkgKey.setForeground(Color.GRAY);
        pkgKey.setFont(new Font("Arial", Font.PLAIN, 13));
        JLabel pkgVal = new JLabel("EGP 10.00");
        pkgVal.setForeground(Color.WHITE);
        pkgVal.setFont(new Font("Monospaced", Font.BOLD, 13));
        pkgVal.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel totKey = new JLabel("Total");
        totKey.setForeground(Color.WHITE);
        totKey.setFont(new Font("Arial", Font.BOLD, 16));
        JLabel totVal = new JLabel("EGP 245.00");
        totVal.setForeground(new Color(255, 110, 20));
        totVal.setFont(new Font("Monospaced", Font.BOLD, 20));
        totVal.setHorizontalAlignment(SwingConstants.RIGHT);

        totalsPanel.add(subKey);
        totalsPanel.add(subVal);
        totalsPanel.add(pkgKey);
        totalsPanel.add(pkgVal);
        totalsPanel.add(totKey);
        totalsPanel.add(totVal);

        summaryPanel.add(summaryTitle, BorderLayout.NORTH);
        summaryPanel.add(summaryScroll, BorderLayout.CENTER);
        summaryPanel.add(totalsPanel, BorderLayout.SOUTH);
        cashPanel.setBackground(new Color(35, 35, 35));
        cashPanel.setLayout(new BorderLayout());

        cashPanel.setBorder(
                new EmptyBorder(25, 25, 25, 25));

        JPanel cashHeader = new JPanel(new BorderLayout(0, 5));
        cashHeader.setBackground(new Color(35, 35, 35));

        JLabel cashTitle = new JLabel("Cash Payment");
        cashTitle.setForeground(Color.WHITE);
        cashTitle.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel cashDescription = new JLabel(
                "Count the cash received before confirming.");
        cashDescription.setForeground(Color.GRAY);
        cashDescription.setFont(new Font("Arial", Font.PLAIN, 13));

        cashHeader.add(cashTitle, BorderLayout.NORTH);
        cashHeader.add(cashDescription, BorderLayout.SOUTH);

        cashPanel.add(cashHeader, BorderLayout.NORTH);

        JPanel amountDuePanel = new JPanel(new BorderLayout(0, 0));

        amountDuePanel.setBackground(new Color(45, 29, 18));
        amountDuePanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(255, 110, 20)),
                        new EmptyBorder(15, 18, 15, 18)));

        JLabel dueLabel = new JLabel("AMOUNT DUE");
        dueLabel.setForeground(new Color(255, 110, 20));
        dueLabel.setFont(new Font("Arial", Font.BOLD, 12));

        JLabel dueValue = new JLabel("EGP 245.00");
        dueValue.setForeground(new Color(255, 110, 20));
        dueValue.setFont(new Font("Monospaced", Font.BOLD, 38));

        amountDuePanel.add(dueLabel, BorderLayout.NORTH);
        amountDuePanel.add(dueValue, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new BorderLayout(0, 8));

        inputPanel.setBackground(new Color(35, 35, 35));

        JLabel cashAmountLabel = new JLabel("Cash Amount");
        cashAmountLabel.setForeground(Color.LIGHT_GRAY);
        cashAmountLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        JTextField cashInput = new JTextField();
        cashInput.setFont(new Font("Arial", Font.PLAIN, 16));
        cashInput.setBackground(new Color(50, 50, 50));
        cashInput.setForeground(Color.WHITE);
        cashInput.setCaretColor(Color.WHITE);
        cashInput.setPreferredSize(new Dimension(100, 45));

        inputPanel.add(cashAmountLabel, BorderLayout.NORTH);
        inputPanel.add(cashInput, BorderLayout.CENTER);

        JPanel changePanel = new JPanel(new BorderLayout(0, 8));
        changePanel.setBackground(new Color(35, 35, 35));

        JPanel changeRow = new JPanel(new BorderLayout());
        changeRow.setBackground(new Color(35, 35, 35));

        JLabel changeLabel = new JLabel("Change due");
        changeLabel.setForeground(Color.LIGHT_GRAY);

        JLabel changeValue = new JLabel("EGP 55.00");
        changeValue.setForeground(Color.WHITE);
        changeValue.setFont(new Font("Monospaced", Font.BOLD, 14));

        changeRow.add(changeLabel, BorderLayout.WEST);
        changeRow.add(changeValue, BorderLayout.EAST);

        JLabel changeDescription = new JLabel(
                "Return this amount to the customer");
        changeDescription.setForeground(Color.GRAY);
        changeDescription.setFont(new Font("Arial", Font.PLAIN, 12));

        changePanel.add(changeRow, BorderLayout.NORTH);
        changePanel.add(changeDescription, BorderLayout.CENTER);
        JPanel detailsPanel = new JPanel();

        detailsPanel.setLayout(
                new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));

        detailsPanel.setBackground(new Color(35, 35, 35));

        amountDuePanel.setPreferredSize(new Dimension(600, 90));
        amountDuePanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 90));
        detailsPanel.add(Box.createVerticalStrut(16));

        detailsPanel.add(amountDuePanel);

        detailsPanel.add(Box.createVerticalStrut(16));

        inputPanel.setPreferredSize(new Dimension(600, 30));
        inputPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 60));

        detailsPanel.add(inputPanel);

        detailsPanel.add(Box.createVerticalStrut(18));

        changePanel.setPreferredSize(new Dimension(600, 45));
        changePanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45));

        detailsPanel.add(changePanel);
        detailsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel buttonsPanel = new JPanel(new BorderLayout(10, 0));
        buttonsPanel.setBackground(new Color(35, 35, 35));
        buttonsPanel.setBorder(
                new EmptyBorder(15, 0, 0, 0));

        JButton backButton = new JButton("Back");
        backButton.setForeground(new Color(255, 110, 20));
        backButton.setBackground(new Color(35, 35, 35));
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setFocusPainted(false);

        JButton confirmButton = new JButton("Confirm Payment");
        confirmButton.setForeground(Color.BLACK);
        confirmButton.setBackground(new Color(255, 110, 20));
        confirmButton.setFont(new Font("Arial", Font.BOLD, 14));
        confirmButton.setFocusPainted(false);

        buttonsPanel.add(backButton, BorderLayout.WEST);
        buttonsPanel.add(confirmButton, BorderLayout.CENTER);

        cashPanel.add(detailsPanel, BorderLayout.CENTER);
        cashPanel.add(buttonsPanel, BorderLayout.SOUTH);

        bodyPanel.add(cashPanel);
        bodyPanel.add(summaryPanel);

        contentPanel.add(bodyPanel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }
}