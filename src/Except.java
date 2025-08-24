//	36.	Write a Java program to demonstrate divide by zero exception, array index bounds exception, null
// exception, multiple catch statements, custom exception
import java.util.Scanner;

class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}
public class Except {
    public static int divideNumbers(int numerator, int denominator) {
        return numerator / denominator;
    }
    public static int getArrayElement(int[] array, int index) {
        return array[index];
    }
    public static int getStringLength(String str) {
        return str.length();
    }
    public static void checkPositiveNumber(int number) throws NegativeNumberException {
        if (number < 0) {
            throw new NegativeNumberException("Number cannot be negative: " + number);
        }
        System.out.println("Valid positive number: " + number);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Java Exception Handling Demonstration \n");

        try {
            System.out.println("1. Demonstrating ArithmeticException (Divide by zero):");
            System.out.print("Enter numerator: ");
            int num = scanner.nextInt();
            System.out.print("Enter denominator: ");
            int den = scanner.nextInt();

            int result = divideNumbers(num, den);
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught: " + e.getMessage());
            System.out.println("Cannot divide by zero!\n");
        }

        try {
            System.out.println("2. Demonstrating ArrayIndexOutOfBoundsException:");
            int[] numbers = {1, 2, 3, 4, 5};
            System.out.print("Enter index to access (0-4): ");
            int index = scanner.nextInt();

            int value = getArrayElement(numbers, index);
            System.out.println("Value at index " + index + ": " + value);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException caught: " + e.getMessage());
            System.out.println("Index is out of bounds!\n");
        }

        try {
            System.out.println("3. Demonstrating NullPointerException:");
            String nullString = null;
            System.out.println("Attempting to get length of null string...");

            int length = getStringLength(nullString);
            System.out.println("String length: " + length);

        } catch (NullPointerException e) {
            System.out.println("NullPointerException caught: " + e.getMessage());
            System.out.println("Cannot perform operation on null object!\n");
        }

        try {
            System.out.println("4. Demonstrating Multiple Catch Blocks:");
            System.out.print("Enter a number to check if positive: ");
            int checkNum = scanner.nextInt();

            checkPositiveNumber(checkNum);

        } catch (NegativeNumberException e) {
            System.out.println("Custom Exception caught: " + e.getMessage());
            System.out.println("Please enter a positive number next time!\n");
        } catch (Exception e) {
            System.out.println("General Exception caught: " + e.getMessage());
        }

        System.out.println("5. Demonstrating Finally Block:");
        try {
            System.out.print("Enter a number to square: ");
            int squareNum = scanner.nextInt();
            int squared = squareNum * squareNum;
            System.out.println("Square: " + squared);
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed - This always runs");
        }

        System.out.println("6. Demonstrating Nested Try-Catch:");
        try {
            System.out.print("Enter array size: ");
            int size = scanner.nextInt();
            int[] arr = new int[size];

            try {
                System.out.print("Enter index to store value: ");
                int storeIndex = scanner.nextInt();
                System.out.print("Enter value to store: ");
                int storeValue = scanner.nextInt();

                arr[storeIndex] = storeValue;
                System.out.println("Value stored successfully!");

            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Inner catch: Invalid index! " + e.getMessage());
            }

        } catch (NegativeArraySizeException e) {
            System.out.println("Outer catch: Array size cannot be negative! " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Outer catch: General exception - " + e.getMessage());
        }
        scanner.close();
    }
}