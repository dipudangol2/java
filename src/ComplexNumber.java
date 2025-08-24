//Write a Java program to add two complex numbers
public class ComplexNumber {
    int real,imaginary;
    public ComplexNumber(int real,int imaginary){
        this.real=real;
        this.imaginary=imaginary;
    }
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        ComplexNumber c1 = new ComplexNumber(1,2);
        ComplexNumber c2 = new ComplexNumber(3,4);
        ComplexNumber c3 = add(c1,c2);
        System.out.println("The sum of "+c1.express()+" and "+c2.express()+" is "+c3.express());

    }
    public static ComplexNumber add(ComplexNumber c1,ComplexNumber c2){
        return new ComplexNumber(c1.real+c2.real,c1.imaginary+c2.imaginary);
    }
    public String express() {
        return real + "+" + imaginary + "i";
    }
}
