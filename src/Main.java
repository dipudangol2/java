class Person {
    private String name;
    private String birthDate;
    public Person(String name, String birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }
    public void displayPersonInfo() {
        System.out.println("Name: " + name);
        System.out.println("Birth Date: " + birthDate);
    }
}
class CollegeGraduate extends Person {
    private final double gpa;
    private final int yearOfGraduation;
    public CollegeGraduate(String name, String birthDate, double gpa, int yearOfGraduation) {
        super(name, birthDate);
        this.gpa = gpa;
        this.yearOfGraduation = yearOfGraduation;
    }
    public void displayGraduateInfo() {
        super.displayPersonInfo();
        System.out.println("GPA: " + gpa);
        System.out.println("Year of Graduation: " + yearOfGraduation);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        Person p1 = new Person("Dipu Dangol", "2002-09-02");
        System.out.println("Person ");
        p1.displayPersonInfo();
        System.out.println();
        CollegeGraduate grad = new CollegeGraduate("Dipu Dangol", "2002-09-02", 3.85, 2023);
        System.out.println("College Graduate ");
        grad.displayGraduateInfo();
    }
}