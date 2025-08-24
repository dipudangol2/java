//Create an abstract class Figure with two instance variables dim1 and dim2.  Add suitable constructors. Add one abstract function called getArea (). Create two subclass called Rectangle and Triangle. Add function getArea () to both of the classes that will find the area of respective figures. Then define main () method that creates an object of each classes and find the area of triangle and rectangle.
abstract class Figure{
    double dim1,dim2;
    public Figure(double dim1,double dim2){
        this.dim1 = dim1;
        this.dim2 = dim2;
    }
    public abstract double getArea();
}
class Rectangle extends Figure{
    public Rectangle(double dim1,double dim2){
        super(dim1,dim2);
    }
    public double getArea(){
        return dim1*dim2;
    }
}
class Triangle extends Figure{
    public Triangle(double dim1,double dim2){
        super(dim1,dim2);
    }
    public double getArea(){
        return (dim1*dim2)/2;
    }
}
public class FigureProgram {
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Rectangle rectangle = new Rectangle(10,50);
        Triangle triangle = new Triangle(10,15);
        System.out.println("Area of rectangle: " + rectangle.getArea() + " square meter");
        System.out.println("Area of triangle: " + triangle.getArea()+ " square meter");
    }
}
