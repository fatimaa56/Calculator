import java.awt.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {
    int boardWidth = 360;
    int boardHeight = 540;

    Color customLightGray = new Color(212, 212, 210);
    Color customDarkGray = new Color(80, 80, 80);
    Color customBlack = new Color(28, 28, 28);
    Color customOrange = new Color(255, 149, 0);

    String[] buttonValues = {
        "AC", "+/-", "%", "÷", 
        "7", "8", "9", "×", 
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "√", "="
    };
    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};
    
    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();

    String A = "0";
    String operator = null;
    String B = null;

    Calculator() {
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 50));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5, 4));
        buttonsPanel.setBackground(customBlack);
        frame.add(buttonsPanel);

        for (String buttonValue : buttonValues) {
            JButton button = new JButton(buttonValue);
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setFocusable(false);
            button.setBorder(new LineBorder(customBlack));

            if (Arrays.asList(topSymbols).contains(buttonValue)) {
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            } else if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                button.setBackground(customOrange);
                button.setForeground(Color.white);
            } else {
                button.setBackground(customDarkGray);
                button.setForeground(Color.white);
            }

            button.addActionListener(e -> handleButtonClick(buttonValue));
            buttonsPanel.add(button);
        }

        frame.setVisible(true);
    }

    void handleButtonClick(String buttonValue) {
        if (Arrays.asList(rightSymbols).contains(buttonValue)) {
            if (buttonValue.equals("=")) {
                if (A != null && operator != null) {
                    B = displayLabel.getText();
                    calculateResult();
                }
            } else { 
                if (operator == null) {
                    A = displayLabel.getText();
                }
                operator = buttonValue;
                displayLabel.setText(A + " " + operator + " "); 
            }
        } 
        else if (Arrays.asList(topSymbols).contains(buttonValue)) {
            if (buttonValue.equals("AC")) {
                clearAll();
                displayLabel.setText("0");
            } else if (buttonValue.equals("+/-")) {
                double numDisplay = Double.parseDouble(displayLabel.getText());
                numDisplay *= -1;
                displayLabel.setText(removeZeroDecimal(numDisplay));
            } else if (buttonValue.equals("%")) {
                double numDisplay = Double.parseDouble(displayLabel.getText());
                numDisplay /= 100;
                displayLabel.setText(removeZeroDecimal(numDisplay));
            }
        } 
        else { // digits or .
            if (buttonValue.equals(".")) {
                if (!displayLabel.getText().contains(".")) {
                    displayLabel.setText(displayLabel.getText() + ".");
                }
            } else {
                if (displayLabel.getText().equals("0") || displayLabel.getText().endsWith(operator + " ")) {
                    displayLabel.setText(buttonValue);
                } else {
                    displayLabel.setText(displayLabel.getText() + buttonValue);
                }
            }
        }
    }

    void calculateResult() {
        try {
            double numA = Double.parseDouble(A);
            double numB = Double.parseDouble(B);
            double result = 0;

            switch (operator) {
                case "+": result = numA + numB; break;
                case "-": result = numA - numB; break;
                case "×": result = numA * numB; break;
                case "÷": 
                    if (numB == 0) {
                        displayLabel.setText("Error");
                        clearAll();
                        return;
                    }
                    result = numA / numB; 
                    break;
            }
            displayLabel.setText(removeZeroDecimal(result));
            clearAll();
        } catch (Exception ex) {
            displayLabel.setText("Error");
            clearAll();
        }
    }

    void clearAll() {
        A = "0";
        operator = null;
        B = null;
    }

    String removeZeroDecimal(double numDisplay) {
        if (numDisplay % 1 == 0) {
            return Integer.toString((int) numDisplay);
        }
        return Double.toString(numDisplay);
    }

    public static void main(String[] args) {
        new Calculator();
    }
} 