//34.	Create a class Box with instance variables length, breadth and height. Add one method getVolume () to compute the volume of box. Use suitable constructors. Create a subclass BoxWeight that extends Box that add one variable weight. Add one function getWeight () that displays the weight of box to this class. Add suitable constructors. Create one more subclass class Shipment that extends BoxWeight.  Add one function getCost () that displays the cost of the box. Add suitable constructors. Then define main () method that creates an object of Shipment that initializes the instance variables through constructor.
class Box{
    double length,breadth,height;
    public Box(double length,double breadth,double height) {
        this.length = length;
        this.breadth = breadth;
        this.height = height;
    }
    public double getVolume() {
        return length * breadth * height;
    }
}
class BoxWeight extends Box{
    double weight;
    public BoxWeight(double length,double breadth,double height,double weight) {
        super(length,breadth,height);
        this.weight = weight;
    }
    public void getWeight() {
        System.out.println("Weight of box: " + weight + " kg");
    }
}
class Shipment extends BoxWeight{
    double cost;
    public Shipment(double length,double breadth,double height,double weight,double cost) {
        super(length,breadth,height,weight);
        this.cost = cost;
    }
    public double getCost() {
        return cost;
    }
}
public class BoxProgram {
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        Shipment shipment = new Shipment(50,700,40,90,50000);
        System.out.println("Volume of box: " + shipment.getVolume() + " cubic meter");
        shipment.getWeight();
        System.out.println("Cost of box: Rs." + shipment.getCost());
    }


}
