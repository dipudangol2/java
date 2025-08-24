
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class GridLayoutExample extends Frame {
    public GridLayoutExample() {
        setTitle("GridLayout Example");
        setLayout(new GridLayout(3, 2, 10, 10));
        Button button1 = new Button("Button 1");
        Button button2 = new Button("Button 2");
        Button button3 = new Button("Button 3");
        Button button4 = new Button("Button 4");
        Button button5 = new Button("Button 5");
        Button button6 = new Button("Button 6");
        add(button1);
        add(button2);
        add(button3);
        add(button4);
        add(button5);
        add(button6);
        setSize(300, 200);
        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        new GridLayoutExample();
    }
}
