//Write a program that checks if the array is sorted or not
import java.util.Scanner;

public class SortCheck {
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size = sc.nextInt();
        int[] array = new int[size];
        boolean isSorted = true;
        System.out.println("Enter the contents of the array:");
        for(int i = 0;i<size;i++){
            array[i] = sc.nextInt();
        }
        for(int i = 1;i<size;i++){
            if(array[i]<array[i-1]) {
                isSorted = false;
                break;
            }
        }
        if(isSorted)
            System.out.println("The array is sorted.");
        else
            System.out.println("The array is not sorted.");

    }
}
