import java.awt.*;
import java.awt.event.*;

public class SmallCalculatorAWT extends Frame implements ActionListener {
    TextField display;
    StringBuilder currentInput = new StringBuilder();

    Button[] numButtons = new Button[10];
    Button bAdd, bSub, bMul, bDiv, bEq, bClear, bDot, bExit;

    SmallCalculatorAWT() {
        setTitle("Grey & Black AWT Calculator");
        setSize(300, 400);
        setLayout(new BorderLayout());
        setBackground(Color.DARK_GRAY);

        display = new TextField();
        display.setEditable(false);
        display.setBackground(Color.BLACK);
        display.setForeground(Color.WHITE);
        display.setFont(new Font("Consolas", Font.BOLD, 22));
        add(display, BorderLayout.NORTH);

        Panel buttonPanel = new Panel();
        buttonPanel.setLayout(new GridLayout(5, 4, 5, 5));
        buttonPanel.setBackground(Color.GRAY);

        for (int i = 0; i < 10; i++) {
            numButtons[i] = new Button(String.valueOf(i));
            styleButton(numButtons[i]);
        }

        bAdd = new Button("+");
        bSub = new Button("-");
        bMul = new Button("*");
        bDiv = new Button("/");
        bEq = new Button("=");
        bClear = new Button("C");
        bDot = new Button(".");
        bExit = new Button("Exit");

        Button[] ops = {bAdd, bSub, bMul, bDiv, bEq, bClear, bDot, bExit};
        for (Button b : ops) {
            styleButton(b);
        }

        buttonPanel.add(numButtons[7]); buttonPanel.add(numButtons[8]); buttonPanel.add(numButtons[9]); buttonPanel.add(bAdd);
        buttonPanel.add(numButtons[4]); buttonPanel.add(numButtons[5]); buttonPanel.add(numButtons[6]); buttonPanel.add(bSub);
        buttonPanel.add(numButtons[1]); buttonPanel.add(numButtons[2]); buttonPanel.add(numButtons[3]); buttonPanel.add(bMul);
        buttonPanel.add(numButtons[0]); buttonPanel.add(bDot);          buttonPanel.add(bEq);           buttonPanel.add(bDiv);
        buttonPanel.add(bClear);        buttonPanel.add(bExit);

        add(buttonPanel, BorderLayout.CENTER);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });

        setVisible(true);
    }

    private void styleButton(Button b) {
        b.setFont(new Font("Arial", Font.BOLD, 16));
        b.setBackground(Color.LIGHT_GRAY);
        b.setForeground(Color.BLACK);
        b.addActionListener(this);
    }

    public void actionPerformed(ActionEvent ae) {
        String cmd = ae.getActionCommand();

        try {
            if (cmd.matches("[0-9]") || cmd.equals(".")) {
                currentInput.append(cmd);
                display.setText(currentInput.toString());
            } else if (cmd.equals("+") || cmd.equals("-") || cmd.equals("*") || cmd.equals("/")) {
                currentInput.append(cmd);
                display.setText(currentInput.toString());
            } else if (cmd.equals("=")) {
                String expr = currentInput.toString();
                double result = evaluateExpression(expr);
                display.setText(removeTrailingZeros(result));
                currentInput.setLength(0);
                currentInput.append(result);
            } else if (cmd.equals("C")) {
                currentInput.setLength(0);
                display.setText("");
            } else if (cmd.equals("Exit")) {
                dispose();
            }
        } catch (Exception e) {
            display.setText("Error");
            currentInput.setLength(0);
        }
    }

    private double evaluateExpression(String expr) {
        double result = 0;
        char lastOp = '+';
        StringBuilder num = new StringBuilder();

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (Character.isDigit(c) || c == '.') {
                num.append(c);
            } else {
                double val = Double.parseDouble(num.toString());
                num.setLength(0);
                result = applyOp(result, val, lastOp);
                lastOp = c;
            }
        }
        if (num.length() > 0) {
            double val = Double.parseDouble(num.toString());
            result = applyOp(result, val, lastOp);
        }
        return result;
    }

    private double applyOp(double result, double val, char op) {
        switch (op) {
            case '+': return result + val;
            case '-': return result - val;
            case '*': return result * val;
            case '/': return result / val;
        }
        return val;
    }

    private String removeTrailingZeros(double value) {
        String s = String.valueOf(value);
        if (s.contains(".")) {
            while (s.endsWith("0")) s = s.substring(0, s.length() - 1);
            if (s.endsWith(".")) s = s.substring(0, s.length() - 1);
        }
        return s;
    }

    public static void main(String[] args) {
        new SmallCalculatorAWT();
    }
}