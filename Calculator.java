package calculator;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Calculator extends JFrame implements ActionListener {

    private final JButton adButton;
    private final JButton sbButton;
    private final JTextField num1Field;
    private final JTextField num2Field;
    private final JTextField resultField;
    private final JLabel firstNumLabel;
    private final JLabel secondNumLabel;
    private final JLabel resultLabel;

    public Calculator() {
        setTitle("Calculator");
        setSize(500, 350);
        setLocationRelativeTo(null); // Center window on screen
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // First Number
        firstNumLabel = new JLabel("First Number");
        firstNumLabel.setBounds(40, 40, 150, 30);
        add(firstNumLabel);

        num1Field = new JTextField();
        num1Field.setBounds(180, 40, 260, 30);
        add(num1Field);

        // Second Number
        secondNumLabel = new JLabel("Second Number");
        secondNumLabel.setBounds(40, 90, 150, 30);
        add(secondNumLabel);

        num2Field = new JTextField();
        num2Field.setBounds(180, 90, 260, 30);
        add(num2Field);

        // Operation Buttons
        adButton = new JButton("Addition");
        adButton.setBounds(40, 150, 190, 35);
        adButton.addActionListener(this);
        add(adButton);

        sbButton = new JButton("Subtraction");
        sbButton.setBounds(250, 150, 190, 35);
        sbButton.addActionListener(this);
        add(sbButton);

        // Result
        resultLabel = new JLabel("Result");
        resultLabel.setBounds(40, 210, 150, 30);
        add(resultLabel);

        resultField = new JTextField();
        resultField.setEditable(false);
        resultField.setBounds(180, 210, 260, 30);
        add(resultField);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double firstValue = Double.parseDouble(num1Field.getText().trim());
            double secondValue = Double.parseDouble(num2Field.getText().trim());

            if (!Double.isFinite(firstValue) || !Double.isFinite(secondValue)) {
                showError("Please enter finite numbers.");
                return;
            }

            double result;
            Object source = e.getSource();
            if (source == adButton) {
                result = firstValue + secondValue;
            } else if (source == sbButton) {
                result = firstValue - secondValue;
            } else {
                return;
            }

            if (!Double.isFinite(result)) {
                showError("Result is too large to display as a finite number.");
                return;
            }

            if (result == (long) result) {
                resultField.setText(Long.toString((long) result));
            } else {
                resultField.setText(Double.toString(result));
            }
        } catch (NumberFormatException ex) {
            showError("Please enter valid numbers in both fields.");
        }
    }

    private void showError(String message) {
        resultField.setText("");
        JOptionPane.showMessageDialog(
            this,
            message,
            "Input Error",
            JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculator frame = new Calculator();
            frame.setVisible(true); // Show after all components are added
        });
    }
}