package com.mycompany.restaurantorderingapplication.view;

import static com.mycompany.restaurantorderingapplication.view.AppStyle.*;
import java.awt.*;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class OrderPanel extends JPanel {
    private final Map<String, Double> m1 = Map.of("Burger", 100.0, "Pizza", 140.0, "Chicken", 130.0),
            m2 = Map.of("None", 0.0, "Fries", 35.0, "Wedges", 40.0),
            m3 = Map.of("Juice", 25.0, "Cola", 20.0, "Water", 10.0);
    private final JComboBox<String> c1 = cb(m1, "Burger"), c2 = cb(m2, "None"), c3 = cb(m3, "Juice");
    private final JSpinner s1 = sp(2, true), s2 = sp(1, false), s3 = sp(1, true);
    private final JCheckBox ex1 = chk("Extra Sauce", true), ex2 = chk("Extra Cheese", false);
    private final JRadioButton r1 = rad("Dine-in", false), r2 = rad("Takeaway", true);
    private final DefaultTableModel tm = new DefaultTableModel(new String[] { "ITEM", "QTY", "AMOUNT" }, 0);
    private final JLabel sub = lb("", WH, 12), fee = lb("", WH, 12), tot = lb("", OR, 18);

    public OrderPanel() {
        setLayout(new BorderLayout());
        setBackground(BG);
        new ButtonGroup() {
            {
                add(r1);
                add(r2);
            }
        };
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 28, 14));
        bar.setBackground(BG);
        bar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, LINE));
        bar.add(lb("Restaurant Ordering App", WH, 13));
        JPanel head = new JPanel(new GridLayout(2, 1, 0, 4));
        head.setOpaque(false);
        head.setBorder(new EmptyBorder(20, 28, 16, 28));
        head.add(lb("Build an order", WH, 26));
        head.add(lb("Choose menu items, quantities and how the order will be served", GR, 12));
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
        g.weightx = 0.62;
        g.insets = new Insets(0, 0, 0, 10);
        grid.add(left(), g);
        g.gridx = 1;
        g.weightx = 0.38;
        g.insets = new Insets(0, 10, 0, 0);
        grid.add(right(), g);
        add(top, BorderLayout.NORTH);
        add(grid, BorderLayout.CENTER);
        upd();
    }

    private JPanel left() {
        JPanel p = card(), rows = new JPanel(new GridBagLayout()), bot = new JPanel(new GridLayout(2, 2, 14, 6));
        rows.setOpaque(false);
        addRow(rows, 0, "Main Meal", c1, s1);
        addRow(rows, 1, "Side", c2, s2);
        addRow(rows, 2, "Drink", c3, s3);
        bot.setOpaque(false);
        bot.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, LINE));
        bot.add(lb("Extras", GR, 11));
        bot.add(lb("Order type", GR, 11));
        JPanel e = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        e.setOpaque(false);
        e.add(ex1);
        e.add(ex2);
        JPanel t = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        t.setOpaque(false);
        t.add(r1);
        t.add(r2);
        bot.add(e);
        bot.add(t);
        JPanel h = new JPanel(new GridLayout(2, 1, 0, 2));
        h.setOpaque(false);
        h.add(lb("Menu selections", WH, 15));
        h.add(lb("Select an item and set its quantity.", GR, 11));
        p.add(h, BorderLayout.NORTH);
        p.add(rows, BorderLayout.CENTER);
        p.add(bot, BorderLayout.SOUTH);
        return p;
    }

    private void addRow(JPanel parent, int idx, String title, JComboBox<String> box, JSpinner sp) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridy = idx * 2;
        g.anchor = GridBagConstraints.WEST;
        int top = idx == 0 ? 0 : 14;
        g.insets = new Insets(top, 0, 4, 14);
        g.gridx = 0;
        g.weightx = 1;
        parent.add(lb(title, GR, 11), g);
        g.gridx = 1;
        g.weightx = 0;
        g.insets = new Insets(top, 0, 4, 0);
        parent.add(lb("Qty", GR, 11), g);
        g.gridy = idx * 2 + 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(0, 0, 0, 14);
        g.gridx = 0;
        g.weightx = 1;
        parent.add(box, g);
        g.fill = GridBagConstraints.NONE;
        g.insets = new Insets(0, 0, 0, 0);
        g.gridx = 1;
        g.weightx = 0;
        parent.add(sp, g);
    }

    private JPanel right() {
        JPanel p = card();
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
        JPanel f = new JPanel(new GridLayout(4, 2, 8, 8));
        f.setOpaque(false);
        f.add(lb("Subtotal", GR, 12));
        f.add(sub);
        f.add(lb("Packaging fee", GR, 12));
        f.add(fee);
        f.add(lb("Total", WH, 15));
        f.add(tot);
        JButton rst = new JButton("Reset"), rev = new JButton("Review Order");
        styleOutlineButton(rst);
        stylePrimaryButton(rev);
        rst.addActionListener(e -> {
            c1.setSelectedItem("Burger");
            c2.setSelectedItem("None");
            c3.setSelectedItem("Juice");
            s1.setValue(2);
            s2.setValue(1);
            s3.setValue(1);
            ex1.setSelected(true);
            ex2.setSelected(false);
            r2.setSelected(true);
            upd();
        });
        rev.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Type: " + (r2.isSelected() ? "Takeaway" : "Dine-in") + "\nTotal: " + tot.getText()));
        f.add(rst);
        f.add(rev);
        p.add(lb("Order summary", WH, 15), BorderLayout.NORTH);
        p.add(sp, BorderLayout.CENTER);
        p.add(f, BorderLayout.SOUTH);
        return p;
    }

    private void upd() {
        s2.setEnabled(!"None".equals(c2.getSelectedItem()));
        tm.setRowCount(0);
        double x = row((String) c1.getSelectedItem(), (int) s1.getValue(), m1)
                + row((String) c2.getSelectedItem(), (int) s2.getValue(), m2)
                + row((String) c3.getSelectedItem(), (int) s3.getValue(), m3);
        if (ex1.isSelected()) {
            tm.addRow(new Object[] { "Extra Sauce", 1, "EGP 10.00" });
            x += 10;
        }
        if (ex2.isSelected()) {
            tm.addRow(new Object[] { "Extra Cheese", 1, "EGP 20.00" });
            x += 20;
        }
        double y = r2.isSelected() ? 10.0 : 0.0;
        sub.setText(String.format("EGP %.2f", x));
        fee.setText(String.format("EGP %.2f", y));
        tot.setText(String.format("EGP %.2f", x + y));
        for (AbstractButton b : new AbstractButton[] { ex1, ex2, r1, r2 }) {
            boolean sel = b.isSelected();
            b.setBackground(sel ? SEL_BG : IN);
            b.setBorder(optionBorder(sel));
        }
    }

    private double row(String k, int q, Map<String, Double> mp) {
        if (k == null || "None".equals(k))
            return 0;
        double a = mp.getOrDefault(k, 0.0) * q;
        tm.addRow(new Object[] { k, q, String.format("EGP %.2f", a) });
        return a;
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

    private JComboBox<String> cb(Map<String, Double> mp, String sel) {
        JComboBox<String> b = new JComboBox<>(mp.keySet().toArray(new String[0]));
        b.setSelectedItem(sel);
        b.setBackground(IN);
        b.setForeground(WH);
        b.setFocusable(false);
        b.setPreferredSize(new Dimension(200, 38));
        b.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> l, Object v, int i, boolean s, boolean f) {
                JLabel c = (JLabel) super.getListCellRendererComponent(l, v, i, false, false);
                c.setBackground(i == -1 ? IN : (s ? CARD : IN));
                c.setForeground(WH);
                c.setBorder(new EmptyBorder(0, 8, 0, 8));
                return c;
            }
        });
        b.addActionListener(e -> upd());
        return b;
    }

    private JSpinner sp(int v, boolean en) {
        JSpinner s = new JSpinner(new SpinnerNumberModel(v, 1, 50, 1));
        s.setEnabled(en);
        s.setPreferredSize(new Dimension(74, 38));
        s.setBorder(BorderFactory.createLineBorder(LINE));
        if (s.getEditor() instanceof JSpinner.DefaultEditor ed) {
            JTextField tf = ed.getTextField();
            tf.setBackground(IN);
            tf.setForeground(en ? WH : GR);
            tf.setCaretColor(WH);
            tf.setSelectionColor(CARD);
            tf.setSelectedTextColor(WH);
            tf.setBorder(new EmptyBorder(0, 8, 0, 8));
        }
        for (Component c : s.getComponents())
            if (c instanceof JButton) {
                c.setBackground(IN);
                c.setForeground(WH);
            }
        s.addChangeListener(e -> upd());
        return s;
    }

    private JCheckBox chk(String t, boolean v) {
        JCheckBox c = new JCheckBox(t, toggleIcon(false, v));
        c.setSelectedIcon(toggleIcon(false, true));
        c.setSelected(v);
        c.setForeground(WH);
        c.setFocusPainted(false);
        c.setOpaque(true);
        c.addActionListener(e -> upd());
        return c;
    }

    private JRadioButton rad(String t, boolean v) {
        JRadioButton r = new JRadioButton(t, toggleIcon(true, v));
        r.setSelectedIcon(toggleIcon(true, true));
        r.setSelected(v);
        r.setForeground(WH);
        r.setFocusPainted(false);
        r.setOpaque(true);
        r.addActionListener(e -> upd());
        return r;
    }
}
