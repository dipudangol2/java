//30.	Create a USMoney class with two integer instance variables dollars and cents. Add a constructor with two parameters for initializing a USMoney object. The constructor should check that the cent   value is between 0 and 99 and, if not, transfer some cents to the dollars variables to make it between 0 and 99. For example, if x is a USMoney object with 5 dollars and 80 cents, and if y is a USMoney object with 1 dollar and 90 cents, then x.plus (y) will return a new USMoney object with 7 dollars and 70 cents. Also, create a main () method that creates to objects of USMoney class and add them.
public class USMoney {
    int dollars;
    int cents;
    public USMoney(int dollars, int cents){
        this.dollars=dollars;
        this.cents=cents;
    }
    public USMoney add(USMoney other){
        int totalCents = this.cents + other.cents;
        int totalDollars = this.dollars + other.dollars + totalCents / 100;
        totalCents = totalCents % 100;
        return new USMoney(totalDollars, totalCents);
    }
    public String express(){
        return dollars + "." + String.format("%02d", cents);
    }
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        USMoney x = new USMoney(5, 80);
        USMoney y = new USMoney(1, 90);
        USMoney z = x.add(y);
        System.out.println("The sum of " + x.express() + " and " + y.express() + " is " + z.express());
    }
}
