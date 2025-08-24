//Write a java program that swaps two elements in an array
import java.util.Scanner;

public class SwapInArray {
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
        System.out.println("Enter the indices of the elements to swap");
        int index1 = sc.nextInt();
        int index2 = sc.nextInt();
        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
        System.out.println("The array after swapping is");
        for(int i=0;i<size;i++){
            System.out.print(array[i]+" ");
        }
    }
}
