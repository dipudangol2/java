//Write a Java program that reads two numbers and swap them.

import java.util.Scanner;

public class NumberSwap {
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Before swapping: a = " + a + ", b = " + b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swapping: a = " + a + ", b = " + b);
    }
}
