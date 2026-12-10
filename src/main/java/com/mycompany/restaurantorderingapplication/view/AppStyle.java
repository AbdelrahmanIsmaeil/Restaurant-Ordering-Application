package com.mycompany.restaurantorderingapplication.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

public final class AppStyle {
    public static final Color BG = new Color(13, 13, 13);
    public static final Color CARD = new Color(18, 18, 18);
    public static final Color IN = new Color(26, 26, 26);
    public static final Color SEL_BG = new Color(58, 28, 12);
    public static final Color LINE = new Color(42, 42, 42);
    public static final Color OR = new Color(235, 94, 12);
    public static final Color WH = new Color(242, 242, 242);
    public static final Color GR = new Color(135, 135, 135);

    private AppStyle() {
    }

    public static Font font(int size, boolean bold) {
        return new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, size);
    }

    public static JLabel label(String text, Color color, int size, boolean bold) {
        JLabel l = new JLabel(text);
        l.setForeground(color);
        l.setFont(font(size, bold));
        return l;
    }

    public static Border cardBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LINE),
                new EmptyBorder(18, 18, 18, 18));
    }

    public static Border optionBorder(boolean selected) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(selected ? OR : LINE),
                new EmptyBorder(6, 10, 6, 10));
    }

    public static void stylePrimaryButton(JButton b) {
        b.setBackground(OR);
        b.setForeground(WH);
        b.setFont(font(13, true));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
    }

    public static void styleOutlineButton(JButton b) {
        b.setBackground(CARD);
        b.setForeground(OR);
        b.setFont(font(13, true));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(OR));
    }

    public static Icon toggleIcon(boolean oval, boolean selected) {
        return new Icon() {
            public int getIconWidth() {
                return 14;
            }

            public int getIconHeight() {
                return 14;
            }

            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(selected ? OR : IN);
                if (oval)
                    g2.fillOval(x, y, 13, 13);
                else
                    g2.fillRect(x, y, 13, 13);
                g2.setColor(selected ? OR : GR);
                if (oval)
                    g2.drawOval(x, y, 13, 13);
                else
                    g2.drawRect(x, y, 13, 13);
                if (selected) {
                    g2.setColor(WH);
                    if (oval)
                        g2.fillOval(x + 4, y + 4, 5, 5);
                    else {
                        g2.setStroke(new BasicStroke(2));
                        g2.drawLine(x + 3, y + 7, x + 6, y + 10);
                        g2.drawLine(x + 6, y + 10, x + 10, y + 4);
                    }
                }
                g2.dispose();
            }
        };
    }
}