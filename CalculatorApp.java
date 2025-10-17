import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Stack;

public class CalculatorApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator().createAndShowGUI());
    }
}

class Calculator {
    private JFrame frame;
    private JTextField display;
    private StringBuilder input = new StringBuilder();

    public void createAndShowGUI() {
        frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 400);
        frame.setLayout(new BorderLayout());

        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        frame.add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4, 4, 5, 5));
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.addActionListener(e -> handleInput(text));
            panel.add(button);
        }

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private void handleInput(String text) {
        if (text.equals("C")) {
            input.setLength(0);
            display.setText("");
        } else if (text.equals("=")) {
            try {
                double result = evaluateExpression(input.toString());
                display.setText(String.valueOf(result));
                input.setLength(0);
            } catch (Exception e) {
                display.setText("Error");
                input.setLength(0);
            }
        } else {
            input.append(text);
            display.setText(input.toString());
        }
    }

    // Basic expression evaluator (supports +, -, *, /)
    private double evaluateExpression(String expr) {
        Stack<Double> numbers = new Stack<>();
        Stack<Character> operators = new Stack<>();
        StringBuilder num = new StringBuilder();

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);

            if (Character.isDigit(ch) || ch == '.') {
                num.append(ch);
            } else if ("+-*/".indexOf(ch) != -1) {
                if (num.length() == 0) throw new RuntimeException("Invalid Expression");
                numbers.push(Double.parseDouble(num.toString()));
                num.setLength(0);

                while (!operators.isEmpty() && precedence(ch) <= precedence(operators.peek())) {
                    compute(numbers, operators.pop());
                }
                operators.push(ch);
            } else {
                throw new RuntimeException("Invalid Character");
            }
        }

        if (num.length() > 0) {
            numbers.push(Double.parseDouble(num.toString()));
        }

        while (!operators.isEmpty()) {
            compute(numbers, operators.pop());
        }

        return numbers.pop();
    }

    private int precedence(char op) {
        return (op == '+' || op == '-') ? 1 : 2;
    }

    private void compute(Stack<Double> numbers, char op) {
        double b = numbers.pop();
        double a = numbers.pop();
        switch (op) {
            case '+': numbers.push(a + b); break;
            case '-': numbers.push(a - b); break;
            case '*': numbers.push(a * b); break;
            case '/':
                if (b == 0) throw new ArithmeticException("Divide by zero");
                numbers.push(a / b);
                break;
        }
    }
}