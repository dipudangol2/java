/*
* 3.	Write a program that finds the largest element and second largest element in an array

* */
import java.util.Arrays;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Scanner;

public class ArrayManip {

    public static Dictionary<String, Integer> FindLargestAndSecondLargest(int[] arr){
        Arrays.sort(arr);
        Dictionary<String,Integer> result = new Hashtable<>();
        result.put("Largest",arr[arr.length-1]);
        result.put("SecondLargest",arr[arr.length-2]);
        return result;

    }
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the array elements:");
        for(int i=0; i<size;i++ ){
            arr[i] = sc.nextInt();
        }
        Dictionary<String, Integer> res = FindLargestAndSecondLargest(arr);
        System.out.println("Largest value of the array:"+res.get("Largest"));
        System.out.println("Second Largest value of the array:"+res.get("SecondLargest"));

    }
}
