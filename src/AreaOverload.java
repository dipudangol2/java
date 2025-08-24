//24.	Write a Java program that finds areas of different geometric shapes using concept of method overloading

import java.util.Scanner;

public class AreaOverload {
    public static int area(int radius){
        return (int) (Math.PI * radius * radius);
    }
    public static int area(int length, int width){
        return length * width;
    }

    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of the circle");
        int radius = sc.nextInt();
        System.out.println("Enter the length and width of the rectangle");
        int length = sc.nextInt();
        int width = sc.nextInt();
        System.out.println("The area of the circle is " + area(radius));
        System.out.println("The area of the rectangle is " + area(length, width));
    }

}
