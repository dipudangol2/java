//8.	Write a Java program to read two integer values m and n and to decide whether m is a multiple of n.
import java.util.*;
public class MultipleCheck {
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want to check:");
        double m = sc.nextDouble();
        System.out.println("Enter the number which you want to check multiple with:");
        double n = sc.nextDouble();
        if(m%n == 0)
            System.out.println(m+ " is a multiple of " + n);
        else
            System.out.println(m+ " is not a multiple of " + n);

    }

}
