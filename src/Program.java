//33.	Create a class Room with instance variables length and breadth. Add one function getArea () that returns the area of the room. Create a subclass MyRoom and add one instance variable height. Add one function getVolume () that returns the volume. Then define main () method that creates two MyRoom objects and find area and volumes of both rooms.
class Room{
    private double length,breadth;
    public Room(double length,double breadth){
        this.length = length;
        this.breadth = breadth;
    }
    public double getArea(){
        return length*breadth;
    }
}
class MyRoom extends Room{
    private final double height;
    public MyRoom(double length,double breadth,double height){
        super(length,breadth);
        this.height = height;
    }
    public double getVolume(){
        return getArea()*height;
    }
}
public class Program {
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        MyRoom room1 = new MyRoom(100,130,30);
        MyRoom room2 = new MyRoom(140,90,50);
        System.out.println("Area of room 1: " + room1.getArea()+" square meter");
        System.out.println("Volume of room 1: " + room1.getVolume() + " cubic meter");
        System.out.println("Area of room 2: " + room2.getArea() + " square meter");
        System.out.println("Volume of room 2: " + room2.getVolume() + " cubic meter");
    }
}
