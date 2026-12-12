package com.mycompany.restaurantorderingapplication.view;

import static com.mycompany.restaurantorderingapplication.view.AppStyle.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class ReceiptPanel extends JPanel {
    private final DefaultTableModel tm = new DefaultTableModel(new String[] { "ITEM", "QTY", "AMOUNT" }, 0);
    private final JLabel sub = lb("", WH, 12), fee = lb("", WH, 12), tot = lb("", OR, 18),
            cash = lb("", WH, 12), chg = lb("", WH, 12), bigChg = lb("", OR, 24),
            extVal = lb("", WH, 12), typeVal = lb("", WH, 12), info = lb("", GR, 11);
    private Runnable onNewOrder;

    public ReceiptPanel() {
        setLayout(new BorderLayout());
        setBackground(BG);

        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 28, 14));
        bar.setBackground(BG);
        bar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, LINE));
        bar.add(lb("Restaurant Ordering App", WH, 13));

        JPanel head = new JPanel(new GridLayout(2, 1, 0, 4));
        head.setOpaque(false);
        head.setBorder(new EmptyBorder(20, 28, 16, 28));
        head.add(lb("Receipt", WH, 26));
        head.add(lb("Review the completed sale and start the next order", GR, 12));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(bar, BorderLayout.NORTH);
        top.add(head, BorderLayout.CENTER);

        JPanel grid = new JPanel(new GridBagLayout());
        grid.setOpaque(false);
        grid.setBorder(new EmptyBorder(0, 28, 24, 28));
        GridBagConstraints g = new GridBagConstraints();
        g.gridy = 0;
        g.fill = GridBagConstraints.BOTH;
        g.weighty = 1;
        g.gridx = 0;
        g.weightx = 0.42;
        g.insets = new Insets(0, 0, 0, 10);
        grid.add(left(), g);
        g.gridx = 1;
        g.weightx = 0.58;
        g.insets = new Insets(0, 10, 0, 0);
        grid.add(right(), g);

        add(top, BorderLayout.NORTH);
        add(grid, BorderLayout.CENTER);
        setData("87042", new Object[][] {
                { "Burger", 2, "EGP 200.00" },
                { "Juice", 1, "EGP 25.00" },
                { "Extra Sauce", 1, "EGP 10.00" }
        }, "Extra Sauce x 1", "Takeaway", 235.0, 10.0, 300.0);
    }

    public void setOnNewOrder(Runnable r) {
        this.onNewOrder = r;
    }

    public void setData(String id, Object[][] rows, String ex, String type, double s, double f, double p) {
        tm.setRowCount(0);
        for (Object[] r : rows) {
            tm.addRow(r);
        }
        double t = s + f;
        double c = Math.max(0.0, p - t);
        info.setText("Cash payment for order " + id + " has been recorded");
        bigChg.setText(String.format("EGP %.2f", c));
        extVal.setText(ex);
        typeVal.setText(type);
        sub.setText(String.format("EGP %.2f", s));
        fee.setText(String.format("EGP %.2f", f));
        tot.setText(String.format("EGP %.2f", t));
        cash.setText(String.format("EGP %.2f", p));
        chg.setText(String.format("EGP %.2f", c));
    }

    private JPanel left() {
        JPanel p = card();
        JPanel topBox = new JPanel(new GridLayout(2, 1, 0, 4));
        topBox.setOpaque(false);
        topBox.add(lb("Payment successful", WH, 16));
        topBox.add(info);

        JPanel box = new JPanel(new GridLayout(2, 1, 0, 6));
        box.setBackground(SEL_BG);
        box.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(OR), new EmptyBorder(14, 16, 14, 16)));
        box.add(label("CHANGE TO RETURN", OR, 10, true));
        box.add(bigChg);

        JPanel mid = new JPanel(new BorderLayout());
        mid.setOpaque(false);
        mid.add(box, BorderLayout.NORTH);

        JButton btn = new JButton("New Order");
        stylePrimaryButton(btn);
        btn.setPreferredSize(new Dimension(0, 38));
        btn.addActionListener(e -> {
            if (onNewOrder != null) {
                onNewOrder.run();
            }
        });

        JPanel bot = new JPanel(new BorderLayout());
        bot.setOpaque(false);
        bot.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, LINE));
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);
        wrap.setBorder(new EmptyBorder(14, 0, 0, 0));
        wrap.add(btn, BorderLayout.CENTER);
        bot.add(wrap, BorderLayout.CENTER);

        p.add(topBox, BorderLayout.NORTH);
        p.add(mid, BorderLayout.CENTER);
        p.add(bot, BorderLayout.SOUTH);
        return p;
    }

    private JPanel right() {
        JPanel p = card();
        JPanel meta = new JPanel(new GridLayout(2, 2, 8, 8));
        meta.setOpaque(false);
        meta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, LINE), new EmptyBorder(0, 0, 10, 0)));
        pair(meta, "Extras", extVal);
        pair(meta, "Order type", typeVal);

        JPanel sum = new JPanel(new GridLayout(5, 2, 8, 8));
        sum.setOpaque(false);
        sum.setBorder(new EmptyBorder(10, 0, 0, 0));
        pair(sum, "Subtotal", sub);
        pair(sum, "Packaging fee", fee);
        pair(sum, "Total", tot);
        pair(sum, "Cash paid", cash);
        pair(sum, "Change", chg);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(meta, BorderLayout.NORTH);
        bottom.add(sum, BorderLayout.SOUTH);

        p.add(lb("Order details", WH, 15), BorderLayout.NORTH);
        p.add(tablePane(), BorderLayout.CENTER);
        p.add(bottom, BorderLayout.SOUTH);
        return p;
    }

    private JScrollPane tablePane() {
        JTable tbl = new JTable(tm);
        tbl.setBackground(CARD);
        tbl.setForeground(WH);
        tbl.setGridColor(LINE);
        tbl.setRowHeight(28);
        tbl.setShowVerticalLines(false);
        tbl.setFocusable(false);
        tbl.getTableHeader().setBackground(CARD);
        tbl.getTableHeader().setForeground(GR);
        JScrollPane sp = new JScrollPane(tbl);
        sp.getViewport().setBackground(CARD);
        sp.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, LINE));
        return sp;
    }

    private void pair(JPanel panel, String k, JLabel v) {
        panel.add(lb(k, "Total".equals(k) ? WH : GR, "Total".equals(k) ? 14 : 12));
        v.setHorizontalAlignment(SwingConstants.RIGHT);
        panel.add(v);
    }

    private JPanel card() {
        JPanel p = new JPanel(new BorderLayout(0, 14));
        p.setBackground(CARD);
        p.setBorder(cardBorder());
        return p;
    }

    private JLabel lb(String t, Color c, int s) {
        return label(t, c, s, true);
    }
}