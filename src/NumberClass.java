//25.	Create a class Number with three int instance variable x , yand z. The class will have one constructor. The class also will contain member function getMax () that will return the largest number. Create a main method that will create an object of Number and will print the largest number.

public class NumberClass {
    int x,y,z;
    public NumberClass(int x, int y, int z){
        this.x = x;
        this.y = y;
        this.z = z;
    }
    public int getMax(){
        return x>y?(x>z?x:z):(y>z?y:z);
    }
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        NumberClass num = new NumberClass(12,23,9);
        System.out.println("The largest number between (12,23,9) is " + num.getMax());
    }

}
