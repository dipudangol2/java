//4. Write a Java program reads a character and check if it is alphabet or not

import java.util.Scanner;
public class CharacterCheck {
    public static void main(String[] args){
        System.out.println("Dipu Dangol (28669/078)");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character:");
        char c = sc.next().charAt(0);
        if((c>='A' && c<='Z') || (c>='a' && c<='z'))
            System.out.println("The input character is an alphabet.");
        else
            System.out.println("The input character is not an alphabet.");

    }
}
