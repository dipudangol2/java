//Write a Java program that reads P,T, and R and find simple interest and amount
import java.util.Scanner;
public class InterestAmount {
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the principal:");
        double principal = sc.nextDouble();
        System.out.println("Enter the time in years:");
        double time = sc.nextDouble();
        System.out.println("Enter the rate:");
        double rate = sc.nextDouble();
        double simpleInterest = (principal*time*rate)/100;
        double amount = principal + simpleInterest;
        System.out.println("Simple Interest: " + simpleInterest);
        System.out.println("Amount: " + amount);
    }
}
