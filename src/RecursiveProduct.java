//16.	Write a Java program that find product of two numbers using recursive method
import java.util.Scanner;
public class RecursiveProduct {
    public static int product(int a, int b){
        if(a<b){
            return product(b,a);
        }
        if(b==0)
            return 0;
        else
            return a+product(a,b-1);
    }
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers you want to find product of:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Product of " + a + " and " + b + " is " + product(a,b));
    }
}
