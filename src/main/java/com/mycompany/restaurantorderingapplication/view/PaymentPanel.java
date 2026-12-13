package com.mycompany.restaurantorderingapplication.view;

import static com.mycompany.restaurantorderingapplication.view.AppStyle.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class PaymentPanel extends JPanel {
    private Runnable onBack;
    private Runnable onConfirmPayment;
    private final DefaultTableModel summaryModel = new DefaultTableModel(new String[] { "ITEM", "QTY", "AMOUNT" }, 0);
    private final JLabel dueValue = label("EGP 245.00", OR, 30, true);
    private final JLabel changeValue = label("EGP 55.00", WH, 13, true);
    private final JLabel subValue = label("EGP 235.00", WH, 12, true);
    private final JLabel feeValue = label("EGP 10.00", WH, 12, true);
    private final JLabel totalValue = label("EGP 245.00", OR, 18, true);
    private final JTextField cashInput = new JTextField();
    private final JLabel cashError = label("", OR, 10, false);
    private JPanel cashInputRow;
    private double subtotal;
    private double packagingFee;
    private double total;

    public PaymentPanel() {
        setLayout(new BorderLayout());
        setBackground(BG);

        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 28, 14));
        bar.setBackground(BG);
        bar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, LINE));
        bar.add(label("Restaurant Ordering App", WH, 13, true));

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 4));
        heading.setOpaque(false);
        heading.setBorder(new EmptyBorder(20, 28, 16, 28));
        heading.add(label("Payment", WH, 26, true));
        heading.add(label("Enter the cash received to complete this order", GR, 12, false));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(bar, BorderLayout.NORTH);
        top.add(heading, BorderLayout.CENTER);

        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(0, 28, 24, 28));
        GridBagConstraints g = new GridBagConstraints();
        g.gridy = 0;
        g.fill = GridBagConstraints.BOTH;
        g.weighty = 1;
        g.gridx = 0;
        g.weightx = 0.62;
        g.insets = new Insets(0, 0, 0, 10);
        content.add(cashCard(), g);
        g.gridx = 1;
        g.weightx = 0.38;
        g.insets = new Insets(0, 10, 0, 0);
        content.add(summaryCard(), g);

        add(top, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
    }

    public void setOnBack(Runnable action) {
        onBack = action;
    }

    public void setOnConfirmPayment(Runnable action) {
        onConfirmPayment = action;
    }

    private JPanel cashCard() {
        JPanel card = card();
        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 5));
        heading.setOpaque(false);
        heading.add(label("Cash Payment", WH, 15, true));
        heading.add(label("Count the cash received before confirming.", GR, 11, false));

        JPanel amountDue = new JPanel(new BorderLayout(0, 4));
        amountDue.setBackground(SEL_BG);
        amountDue.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(OR), new EmptyBorder(14, 16, 14, 16)));
        amountDue.setPreferredSize(new Dimension(0, 90));
        amountDue.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));
        amountDue.setMinimumSize(new Dimension(0, 90));
        amountDue.add(label("AMOUNT DUE", OR, 11, true), BorderLayout.NORTH);
        amountDue.add(dueValue, BorderLayout.CENTER);

        cashInput.setFont(font(14, true));
        cashInput.setBackground(IN);
        cashInput.setForeground(WH);
        cashInput.setCaretColor(WH);
        cashInput.setBorder(new EmptyBorder(8, 2, 8, 8));
        cashInput.setPreferredSize(new Dimension(100, 44));

        JLabel egpPrefix = label("EGP", GR, 12, true);
        egpPrefix.setBorder(new EmptyBorder(0, 10, 0, 8));
        cashInputRow = new JPanel(new BorderLayout());
        cashInputRow.setBackground(IN);
        cashInputRow.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LINE), new EmptyBorder(0, 0, 0, 0)));
        cashInputRow.setPreferredSize(new Dimension(0, 44));
        cashInputRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        cashInputRow.setMinimumSize(new Dimension(0, 44));
        cashInputRow.add(egpPrefix, BorderLayout.WEST);
        cashInputRow.add(cashInput, BorderLayout.CENTER);

        JPanel input = new JPanel(new BorderLayout(0, 7));
        input.setOpaque(false);
        input.setPreferredSize(new Dimension(0, 82));
        input.setMaximumSize(new Dimension(Integer.MAX_VALUE, 82));
        input.setMinimumSize(new Dimension(0, 82));
        input.add(label("Cash Amount", GR, 11, false), BorderLayout.NORTH);
        input.add(cashInputRow, BorderLayout.CENTER);
        cashError.setVisible(false);
        input.add(cashError, BorderLayout.SOUTH);

        JPanel change = new JPanel(new GridLayout(2, 1, 0, 5));
        change.setOpaque(false);
        change.setPreferredSize(new Dimension(0, 44));
        change.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        change.setMinimumSize(new Dimension(0, 44));
        JPanel changeRow = new JPanel(new BorderLayout());
        changeRow.setOpaque(false);
        changeRow.add(label("Change due", WH, 12, false), BorderLayout.WEST);
        changeValue.setHorizontalAlignment(SwingConstants.RIGHT);
        changeRow.add(changeValue, BorderLayout.EAST);
        cashInput.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { updateChange(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { updateChange(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { updateChange(); }
        });
        change.add(changeRow);
        change.add(label("Return this amount to the customer", GR, 11, false));

        JPanel details = new JPanel();
        details.setOpaque(false);
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
        details.add(amountDue);
        details.add(Box.createVerticalStrut(16));
        details.add(input);
        details.add(Box.createVerticalStrut(18));
        details.add(change);

        JButton back = new JButton("Back");
        styleOutlineButton(back);
        JButton confirm = new JButton("Confirm Payment");
        stylePrimaryButton(confirm);
        back.addActionListener(e -> {
            if (onBack != null) {
                onBack.run();
            }
        });
        confirm.addActionListener(e -> {
            if (getPaidCash() < total) {
                showCashError();
                return;
            }
            clearCashError();
            if (onConfirmPayment != null) onConfirmPayment.run();
        });

        JPanel buttons = new JPanel(new GridLayout(1, 2, 10, 0));
        buttons.setOpaque(false);
        buttons.setBorder(new EmptyBorder(14, 0, 0, 0));
        buttons.add(back);
        buttons.add(confirm);

        card.add(heading, BorderLayout.NORTH);
        card.add(details, BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);
        return card;
    }

    private JPanel summaryCard() {
        JPanel card = card();
        JTable table = new JTable(summaryModel);
        table.setBackground(CARD);
        table.setForeground(WH);
        table.setGridColor(LINE);
        table.setRowHeight(28);
        table.setShowVerticalLines(false);
        table.setFocusable(false);
        table.getTableHeader().setBackground(CARD);
        table.getTableHeader().setForeground(GR);

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(CARD);
        scroll.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, LINE));

        JPanel totals = new JPanel(new GridLayout(3, 2, 8, 8));
        totals.setOpaque(false);
        totals.add(label("Subtotal", GR, 12, true));
        subValue.setHorizontalAlignment(SwingConstants.RIGHT);
        totals.add(subValue);
        totals.add(label("Packaging fee", GR, 12, true));
        feeValue.setHorizontalAlignment(SwingConstants.RIGHT);
        totals.add(feeValue);
        totals.add(label("Total", WH, 15, true));
        totalValue.setHorizontalAlignment(SwingConstants.RIGHT);
        totals.add(totalValue);

        card.add(label("Order summary", WH, 15, true), BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        card.add(totals, BorderLayout.SOUTH);
        return card;
    }

    public void setOrderData(Object[][] rows, double subtotal, double packagingFee) {
        this.subtotal = subtotal;
        this.packagingFee = packagingFee;
        this.total = subtotal + packagingFee;
        summaryModel.setRowCount(0);
        for (Object[] row : rows) {
            summaryModel.addRow(row);
        }
        subValue.setText(String.format("EGP %.2f", subtotal));
        feeValue.setText(String.format("EGP %.2f", packagingFee));
        totalValue.setText(String.format("EGP %.2f", total));
        dueValue.setText(String.format("EGP %.2f", total));
        cashInput.setText("");
        updateChange();
    }

    public double getPaidCash() {
        String value = cashInput.getText().replace("EGP", "").replace(",", "").trim();
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException ex) {
            return 0.0;
        }
    }

    private void updateChange() {
        double paid = getPaidCash();
        double change = Math.max(0.0, paid - total);
        changeValue.setText(String.format("EGP %.2f", change));
        changeValue.setForeground(paid >= total ? WH : OR);
        if (paid < total && !cashInput.getText().trim().isEmpty()) {
            showCashError();
        } else {
            clearCashError();
        }
    }

    private void showCashError() {
        cashError.setText("Insufficient cash. Enter at least " + String.format("EGP %.2f", total));
        cashError.setVisible(true);
        cashInputRow.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(OR), new EmptyBorder(0, 0, 0, 0)));
        revalidate();
        repaint();
    }

    private void clearCashError() {
        cashError.setText("");
        cashError.setVisible(false);
        cashInputRow.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LINE), new EmptyBorder(0, 0, 0, 0)));
        revalidate();
        repaint();
    }

    private void addTotal(JPanel panel, String title, String value, Color titleColor, int titleSize,
            Color valueColor, int valueSize) {
        panel.add(label(title, titleColor, titleSize, true));
        JLabel amount = label(value, valueColor, valueSize, true);
        amount.setHorizontalAlignment(SwingConstants.RIGHT);
        panel.add(amount);
    }

    private JPanel card() {
        JPanel panel = new JPanel(new BorderLayout(0, 14));
        panel.setBackground(CARD);
        panel.setBorder(cardBorder());
        return panel;
    }
}