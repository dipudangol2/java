//19.	Write a Java program to find the largest number among four different numbers using conditional operator
import java.util.Scanner;
public class LargeAmongFour {
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter four numbers to find the largest:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int largestOfFirst = a>b ? a:b;
        int largestOfSecond = c>d ? c:d;
        int largest = largestOfFirst>largestOfSecond ? largestOfFirst:largestOfSecond;
        System.out.println("The largest number between ("+a+", "+b+", "+c+", "+d+") is " + largest);

    }
}
