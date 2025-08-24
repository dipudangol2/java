//Write a Java program that will obtain the length and width of a rectangle from the user and compute its area and perimeter and reads radius of circle and finds area and circumference.

import java.text.DecimalFormat;
import java.util.Scanner;

class Circle{
    double radius;
    public Circle(double radius){
        this.radius = radius;
    }
    double computeArea(){
        return Math.PI*radius*radius;
    }
    double computePerimeter(){
        return 2*Math.PI*radius;
    }
}
class Rect{
    double length,breadth;
    public Rect(double length, double breadth){
        this.length = length;
        this.breadth = breadth;
    }
    double computeArea(){
        return length*breadth;
    }
    double computePerimeter(){
        return 2*(length+breadth);
    }
}
public class AreaPeriCircum {
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#.###");
        System.out.println("Enter the length and breadth of the rectangle:");
        double length = sc.nextDouble();
        double breadth = sc.nextDouble();
        Rect rect = new Rect(length,breadth);
        System.out.println("Area of the rectangle: " + df.format(rect.computeArea()));
        System.out.println("Perimeter of the rectangle: " + df.format(rect.computePerimeter()));
        System.out.println("Enter the radius of the circle:");
        double radius = sc.nextDouble();
        Circle circle = new Circle(radius);
        System.out.println("Area of the circle: " + df.format(circle.computeArea()));
        System.out.println("Circumference of the circle: " + df.format(circle.computePerimeter()));

    }
}
