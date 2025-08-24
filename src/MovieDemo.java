import java.io.*;

class Movie implements Serializable {
    int id;
    String genre;

    public Movie(int id, String genre) {
        this.id = id;
        this.genre = genre;
    }
}
public class MovieDemo {
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        Movie movie1 = new Movie(1, "Comedy");
        Movie movie2 = new Movie(2, "Comedy");
        Movie movie3 = new Movie(3, "Suspense");
        Movie movie4 = new Movie(4, "Comedy");
        Movie movie5 = new Movie(5, "Thriller");
        Movie movie6 = new Movie(6, "Comedy");

        Movie[] movies = {movie1, movie2, movie3, movie4, movie5, movie6};

        try (FileOutputStream fileOut = new FileOutputStream("Comedy.dat");
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

            for (Movie m : movies) {
                if (m.genre.equalsIgnoreCase("Comedy")) {
                    out.writeObject(m);
                }
            }
            System.out.println("Serialized Comedy movies saved in Comedy.dat");

        } catch (IOException e) {
            System.out.println("Exception occurred while writing: " + e);
        }
        try (FileInputStream fileIn = new FileInputStream("Comedy.dat");
             ObjectInputStream in = new ObjectInputStream(fileIn)) {

            while (true) {
                try {
                    Movie m = (Movie) in.readObject();
                    System.out.println(m.id + " " + m.genre);
                } catch (EOFException eof) {
                    break;
                }
            }

        } catch (Exception e) {
            System.out.println("Exception occurred while reading: " + e);
        }
    }
}
