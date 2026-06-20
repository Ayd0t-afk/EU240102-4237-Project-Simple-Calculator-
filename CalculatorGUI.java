import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorGUI extends JFrame {
    private JTextField display;
    private double firstNumber;
    private String operator;

    public CalculatorGUI() {
        setTitle("Calculator");
        setSize(300, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", ".", "+",
            "=", "", "", ""
        };

        for (String text : buttons) {
            if (text.isEmpty()) {
                panel.add(new JLabel());
                continue;
            }

            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.addActionListener(new ButtonClickListener());
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            // Numbers
            if ("0123456789".contains(command)) {
                display.setText(display.getText() + command);
            }

            // Decimal point
            else if (".".equals(command)) {
                if (!display.getText().contains(".")) {
                    if (display.getText().isEmpty()) {
                        display.setText("0.");
                    } else {
                        display.setText(display.getText() + ".");
                    }
                }
            }

            // Operators
            else if ("+-*/".contains(command)) {
                if (display.getText().isEmpty()) {
                    return;
                }

                try {
                    firstNumber = Double.parseDouble(display.getText());
                    operator = command;
                    display.setText("");
                } catch (NumberFormatException ex) {
                    display.setText("Error");
                }
            }

            // Equals
            else if ("=".equals(command)) {
                if (display.getText().isEmpty() || operator == null) {
                    return;
                }

                try {
                    double secondNumber = Double.parseDouble(display.getText());
                    double result = 0;

                    switch (operator) {
                        case "+":
                            result = firstNumber + secondNumber;
                            break;

                        case "-":
                            result = firstNumber - secondNumber;
                            break;

                        case "*":
                            result = firstNumber * secondNumber;
                            break;

                        case "/":
                            if (secondNumber == 0) {
                                display.setText("Error");
                                operator = null;
                                return;
                            }
                            result = firstNumber / secondNumber;
                            break;
                    }

                    // Format integer results without .0
                    if (result == (long) result) {
                        display.setText(String.valueOf((long) result));
                    } else {
                        display.setText(String.valueOf(result));
                    }

                    // Allow continued calculations
                    firstNumber = result;
                    operator = null;

                } catch (NumberFormatException ex) {
                    display.setText("Error");
                }
            }

            // Clear
            else if ("C".equals(command)) {
                display.setText("");
                firstNumber = 0;
                operator = null;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CalculatorGUI::new);
    }
}
