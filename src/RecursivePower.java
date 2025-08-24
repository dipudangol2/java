//17.	Write a Java program that find x to the power y using recursive method


import java.util.Scanner;

public class RecursivePower {
    public static int power(int x, int y){
        if(y==0)
            return 1;
        else
            return x*power(x,y-1);
    }
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int x = sc.nextInt();
        System.out.print("Enter the power you want to raise it to:");
        int y = sc.nextInt();
        System.out.println("Value of " + x + " to the power " + y + " is " + power(x,y));
    }
}

