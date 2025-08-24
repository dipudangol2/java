import java.awt.*;
import java.awt.event.*;
public class FlowLayoutExample extends Frame {
    public FlowLayoutExample() {
        setTitle("FlowLayout Example");
        setLayout(new FlowLayout(FlowLayout.LEFT, 10, 20));
        Button button1 = new Button("Button 1");
        Button button2 = new Button("Button 2");
        Button button3 = new Button("Button 3");
        Button button4 = new Button("Button 4");
        Button button5 = new Button("Button 5");
        add(button1);
        add(button2);
        add(button3);
        add(button4);
        add(button5);
        setSize(400, 200);
        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }
    public static void main(String[] args) {
        new FlowLayoutExample();
    }
}