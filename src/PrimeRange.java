//18.	Write Java program to print prime numbers from 300 to 500 using method
public class PrimeRange {
    public static boolean isPrime(int n){
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0)
                return false;
        }
        return true;
    }
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        System.out.println("Prime numbers from 300 to 500 are:");
        for(int i=300;i<=500;i++){
            if(isPrime(i))
                System.out.print(i+" ");
        }
    }
}
