//Write a Java program that sorts a given array.
import java.util.Scanner;

public class ArraySort {
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size = sc.nextInt();
        int[] array = new int[size];
        System.out.println("Enter the contents of the array:");
        for(int i = 0;i<size;i++){
            array[i] = sc.nextInt();
        }
        System.out.println("The array contents are:");
        System.out.print("Before sorting:[ ");
        for(int item: array){
            System.out.print(item+" ");
        }
        System.out.println("]");
        for(int i = 0;i<size;i++){
            for(int j = i+1;j<size;j++){
                if(array[i]>array[j]){
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
        System.out.print("After Sorting:[ ");
        for(int item: array){
            System.out.print(item+" ");
        }
        System.out.println("]");


    }
}
