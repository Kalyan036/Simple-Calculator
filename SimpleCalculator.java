import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class SimpleCalculator extends JFrame implements ActionListener {

    private final JTextField f;
    private boolean s = true;

    public SimpleCalculator() {
        setTitle("Simple Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(340, 460);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        f = new JTextField("0");
        f.setEditable(false);
        f.setHorizontalAlignment(JTextField.RIGHT);
        f.setFont(new Font("SansSerif", Font.BOLD, 32));
        f.setBackground(new Color(245, 247, 250));
        f.setBorder(BorderFactory.createEmptyBorder(15, 12, 15, 12));
        add(f, BorderLayout.NORTH);

        JPanel p = new JPanel(new GridLayout(5, 4, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        String[] a = {
            "C", "DEL", "/", "*",
            "7", "8", "9", "-",
            "4", "5", "6", "+",
            "1", "2", "3", "=",
            "0", ".", "", ""
        };

        for (String t : a) {
            if (t.isEmpty()) {
                p.add(new JLabel());
                continue;
            }

            JButton b = new JButton(t);
            b.setFont(new Font("SansSerif", Font.BOLD, 20));
            b.setFocusPainted(false);
            b.addActionListener(this);

            if (t.equals("C") || t.equals("DEL")) {
                b.setBackground(new Color(255, 224, 224));
            } else if ("/*-+=".contains(t)) {
                b.setBackground(new Color(224, 238, 255));
            } else {
                b.setBackground(Color.WHITE);
            }

            p.add(b);
        }

        add(p, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String c = e.getActionCommand();

        switch (c) {
            case "C":
                f.setText("0");
                s = true;
                break;

            case "DEL":
                String u = f.getText();
                if (u.length() > 1 && !u.equals("Error")) {
                    f.setText(u.substring(0, u.length() - 1));
                } else {
                    f.setText("0");
                    s = true;
                }
                break;

            case "=":
                eval();
                s = true;
                break;

            case "+":
            case "-":
            case "*":
            case "/":
                addOp(c);
                s = false;
                break;

            case ".":
                addDec();
                s = false;
                break;

            default:
                if (s || f.getText().equals("0") || f.getText().equals("Error")) {
                    f.setText(c);
                    s = false;
                } else {
                    f.setText(f.getText() + c);
                }
                break;
        }
    }

    private void addOp(String o) {
        String x = f.getText();
        if (x.equals("Error")) {
            f.setText("0 " + o + " ");
            return;
        }

        String y = x.trim();
        if (y.endsWith("+") || y.endsWith("-") || y.endsWith("*") || y.endsWith("/")) {
            f.setText(y.substring(0, y.length() - 1).trim() + " " + o + " ");
        } else {
            f.setText(y + " " + o + " ");
        }
    }

    private void addDec() {
        String x = f.getText();
        if (s || x.equals("Error")) {
            f.setText("0.");
            return;
        }

        String[] m = x.trim().split("\\s+");
        String z = m[m.length - 1];
        if (!z.contains(".")) {
            f.setText(x + ".");
        }
    }

    private void eval() {
        try {
            String x = f.getText().trim();
            if (x.isEmpty() || x.equals("Error")) return;

            if (x.endsWith("+") || x.endsWith("-") || x.endsWith("*") || x.endsWith("/")) {
                x = x.substring(0, x.length() - 1).trim();
            }

            double r = calc(x);
            if (Double.isNaN(r) || Double.isInfinite(r)) {
                f.setText("Error");
                return;
            }

            if (r == (long) r) {
                f.setText(String.valueOf((long) r));
            } else {
                f.setText(String.valueOf(r));
            }
        } catch (Exception ex) {
            f.setText("Error");
        }
    }

    private double calc(String x) {
        String[] k = x.split("\\s+");
        List<Double> n = new ArrayList<>();
        List<String> o = new ArrayList<>();

        for (int i = 0; i < k.length; i++) {
            if (i % 2 == 0) {
                n.add(Double.parseDouble(k[i]));
            } else {
                o.add(k[i]);
            }
        }

        int i = 0;
        while (i < o.size()) {
            String p = o.get(i);
            if (p.equals("*") || p.equals("/")) {
                double l = n.get(i);
                double r = n.get(i + 1);
                if (p.equals("/") && r == 0) {
                    throw new ArithmeticException();
                }
                double v = p.equals("*") ? (l * r) : (l / r);
                n.set(i, v);
                n.remove(i + 1);
                o.remove(i);
            } else {
                i++;
            }
        }

        double t = n.get(0);
        for (int j = 0; j < o.size(); j++) {
            String p = o.get(j);
            double w = n.get(j + 1);
            if (p.equals("+")) {
                t += w;
            } else if (p.equals("-")) {
                t -= w;
            }
        }

        return t;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SimpleCalculator g = new SimpleCalculator();
            g.setVisible(true);
        });
    }
}