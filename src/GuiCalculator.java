import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class GuiCalculator extends JFrame {
    private JTextField num1Field, num2Field;
    private JLabel resultLabel;
    public GuiCalculator() {
        setTitle("Sum and Difference Calculator");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2));
        add(new JLabel("First Number:"));
        num1Field = new JTextField();
        add(num1Field);
        add(new JLabel("Second Number:"));
        num2Field = new JTextField();
        add(num2Field);
        add(new JLabel("Result:"));
        resultLabel = new JLabel("Click or press mouse");
        add(resultLabel);
        JPanel buttonPanel = new JPanel();
        JButton calculateButton = new JButton("Calculate");
        calculateButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                calculateSum();
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                calculateDifference();
            }
        });
        buttonPanel.add(calculateButton);
        add(buttonPanel);
        setVisible(true);
    }
    private void calculateSum() {
        try {
            double num1 = Double.parseDouble(num1Field.getText());
            double num2 = Double.parseDouble(num2Field.getText());
            resultLabel.setText("Sum: " + (num1 + num2));
        } catch (NumberFormatException e) {
            resultLabel.setText("Invalid input!");
        }
    }
    private void calculateDifference() {
        try {
            double num1 = Double.parseDouble(num1Field.getText());
            double num2 = Double.parseDouble(num2Field.getText());
            resultLabel.setText("Difference: " + (num1 - num2));
        } catch (NumberFormatException e) {
            resultLabel.setText("Invalid input!");
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GuiCalculator());
    }
}