//55.	Create an interface Exam with methods setExam(String division, int mark) and showExam(), create a class named test that implements the interface Exam and then display the records.
interface Exam {
    void setExam(String division, int mark);
    void showExam();
}
class Test implements Exam {
    String division;
    int mark;
    public void setExam(String division, int mark) {
        this.division = division;
        this.mark = mark;
    }
    public void showExam() {
        System.out.println("Division: " + division);
        System.out.println("Mark: " + mark);
    }
}
public class InterfaceExam {
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        Test test = new Test();
        test.setExam("A", 90);
        test.showExam();
    }
}
