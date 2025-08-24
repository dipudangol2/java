//A non-empty array A of length n is called on array of all possibilities if it contains all numbers between 0 and A.length-1 inclusive. Write a method named is All Possibilities that accepts an integer array and returns 1 if the array is an array of all possiblities, otherwise it returns 0.
public class AllPossibleArray {
    public static int isAllPossibilities(int[] a) {
        if (a == null || a.length == 0) {
            return 0;
        }
        boolean[] found = new boolean[a.length];
        for (int i = 0; i < a.length; i++) {
            int num = a[i];
            if (num < 0 || num >= a.length) {
                return 0;
            }
            found[num] = true;
        }
        for (int i = 0; i < found.length; i++) {
            if (!found[i]) {
                return 0;
            }
        }
        return 1;
    }

    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        int[] arr1 = {1, 2, 0, 3};
        int[] arr2 = {1, 2, 3};
        int[] arr3 = {1, 2, 0, 3, 5};
        int[] arr4 = {0};
        int[] arr5 = {};
        int[] arr6 = {3, 2, 1, 0};
        int[] arr7 = {1, 1, 0};

        System.out.println("For array {1, 2, 0, 3}: " + isAllPossibilities(arr1));
        System.out.println("For array {1, 2, 3}: " + isAllPossibilities(arr2));
        System.out.println("For array {1, 2, 0, 3, 5}: " + isAllPossibilities(arr3));
        System.out.println("For array {0}: " + isAllPossibilities(arr4));
        System.out.println("For array {}: " + isAllPossibilities(arr5));
        System.out.println("For array {3, 2, 1, 0}: " + isAllPossibilities(arr6));
        System.out.println("For array {1, 1, 0}: " + isAllPossibilities(arr7));
    }
}
