//Write a Java program to read data file form the file “text.txt” and write the data file into the file “best.txt”
import java.io.*;
public class ReadAndWrite {
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        try {
            FileReader fr = new FileReader("text.txt");
            FileWriter fw = new FileWriter("best.txt");
            int i;
            while((i=fr.read()) != -1){
                fw.write(i);
            }
            fr.close();
            fw.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
