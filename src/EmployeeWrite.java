import java.io.*;

 class Employee{
    String name;
    int age;
    public Employee(String name, int age){
        this.name = name;
        this.age = age;
    }
}

public class EmployeeWrite{
    public static void main(String[] args) {
        Employee e1 = new Employee("Dipu", 21);

        try{
            FileOutputStream out = new FileOutputStream("emp.doc");
            ObjectOutputStream obj = new ObjectOutputStream(out);
            obj.writeObject(e1);
            obj.close();
            out.close();

        }
        catch (Exception e){
            System.out.println("Exception occured:"+e);
        }
    }
}