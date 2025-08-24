import java.awt.*;
import java.awt.event.*;
public class EmployeeForm extends Frame {
    Label labelEid, labelEname, labelSalary, labelGender;
    TextField tfEid, tfEname, tfSalary;
    Choice choiceGender;
    Button submitButton;
    public EmployeeForm() {
        setTitle("Employee Information Form");
        labelEid = new Label("Employee ID:");
        labelEname = new Label("Employee Name:");
        labelSalary = new Label("Salary:");
        labelGender = new Label("Gender:");
        tfEid = new TextField();
        tfEname = new TextField();
        tfSalary = new TextField();
        choiceGender = new Choice();
        choiceGender.add("Male");
        choiceGender.add("Female");
        choiceGender.add("Other");
        submitButton = new Button("Submit");
        setLayout(new GridLayout(5, 2));
        add(labelEid);
        add(tfEid);
        add(labelEname);
        add(tfEname);
        add(labelSalary);
        add(tfSalary);
        add(labelGender);
        add(choiceGender);
        add(submitButton);
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String eid = tfEid.getText();
                String ename = tfEname.getText();
                String salary = tfSalary.getText();
                String gender = choiceGender.getSelectedItem();
                System.out.println("Employee Information:");
                System.out.println("Employee ID: " + eid);
                System.out.println("Employee Name: " + ename);
                System.out.println("Salary: " + salary);
                System.out.println("Gender: " + gender);
            }
        });
        setSize(300, 250);
        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }
    public static void main(String[] args) {
        new EmployeeForm();
    }
}