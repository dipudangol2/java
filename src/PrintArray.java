//21.	Write a java program that prints elements of an array using for each type of loop.
import java.util.Scanner;
public class PrintArray {
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int size = sc.nextInt();
        int[] array = new int[size];
        System.out.println("Enter the array elements");
        for(int i=0;i<size;i++){
            array[i] = sc.nextInt();
        }
        System.out.println("The array elements are:");
        for(int item: array){
            System.out.print(item+" ");
        }
    }
}
