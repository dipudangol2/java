//28.	Create a class Swapper class with two integer instance variable x and y and constructor with two parameters that initializes the two variables. Also include three member functions: A getX () that returns x, a getY () function that returns y, a void swap () method that swaps the values of x and y. Then define a main() method to create an object of Swapper class and swap the value of instance variables
public class Swapper {
    int x,y;
    public Swapper(int x,int y){
        this.x=x;
        this.y=y;
    }
    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }
    public void swap(){
        int temp = x;
        x = y;
        y = temp;
    }
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Swapper s = new Swapper(1,2);
        System.out.println("Before swap: "+s.getX()+" "+s.getY());
        s.swap();
        System.out.println("After swap: "+s.getX()+" "+s.getY());
    }
}
