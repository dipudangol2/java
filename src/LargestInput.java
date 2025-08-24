//5.	Given three numbers, write a Java program to read three numbers from keyword and print out the largest of them.
import java.util.Scanner;
public class LargestInput {
    public static int FindLargest(int a , int b , int c){
        return a>b?(a>c?a:c):(b>c?b:c);
    }
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers to find the largest:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println("The largest number between ("+a+", "+b+", "+c +") is " + FindLargest(a,b,c));
    }
}
