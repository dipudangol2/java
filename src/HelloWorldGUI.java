import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class HelloWorldGUI extends JFrame {
    private JTextField textField;
    private JButton button;
    public HelloWorldGUI() {
        setTitle("Hello World GUI");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        textField = new JTextField(20);
        textField.setEditable(false);
        button = new JButton("Click Me!");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textField.setText("Hello World!");
            }
        });
        add(textField);
        add(button);
        setVisible(true);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HelloWorldGUI());
    }
}