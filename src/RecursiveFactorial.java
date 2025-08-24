//Write a Java program that finds factorial of a positive number using recursive method
import java.util.Scanner;
public class RecursiveFactorial {
    public static int calculateFactorial(int n){
        if(n==0)
            return 1;
        else
            return n*calculateFactorial(n-1);
    }
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number:");
        int n = sc.nextInt();
        System.out.println("Factorial of " + n + " is " + calculateFactorial(n));
    }
}
