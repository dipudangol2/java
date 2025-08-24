//23.	Write a Java program that finds sum of two and three numbers using concept of method overloading
import java.util.Scanner;

public class SumOverload {
    public static int sum(int a, int b){
        return a + b;
    }
    public static int sum(int a, int b, int c){
        return a + b + c;
    }
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        int num1 = sc.nextInt();
        System.out.println("Enter the second number");
        int num2 = sc.nextInt();
        System.out.println("Enter the third number");
        int num3 = sc.nextInt();
        System.out.println("The sum of the first two numbers is " + sum(num1, num2));
        System.out.println("The sum of the first three numbers is " + sum(num1, num2, num3));
    }

}
