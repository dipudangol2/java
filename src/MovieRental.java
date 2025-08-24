import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class MovieRental extends JFrame {
    private JTextField idField, titleField, genreField, languageField, lengthField;
    private JButton okButton;
    public MovieRental() {
        setTitle("Movie Rental System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2));
        add(new JLabel("Movie ID:"));
        idField = new JTextField();
        add(idField);
        add(new JLabel("Title:"));
        titleField = new JTextField();
        add(titleField);
        add(new JLabel("Genre:"));
        genreField = new JTextField();
        add(genreField);
        add(new JLabel("Language:"));
        languageField = new JTextField();
        add(languageField);
        add(new JLabel("Length (min):"));
        lengthField = new JTextField();
        add(lengthField);
        okButton = new JButton("OK");
        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                insertMovieData();
            }
        });
        add(okButton);
        setVisible(true);
    }
    private void insertMovieData() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mrs", "root", "");
            String sql = "INSERT INTO Movie (id, Title, Genre, Language, Length) VALUES (?, ?, ?, ?,?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, Integer.parseInt(idField.getText()));
            pstmt.setString(2, titleField.getText());
            pstmt.setString(3, genreField.getText());
            pstmt.setString(4, languageField.getText());
            pstmt.setInt(5, Integer.parseInt(lengthField.getText()));
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Movie data inserted successfully!");
                clearFields();
            }
            conn.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex);
        }
    }
    private void clearFields() {
        idField.setText("");
        titleField.setText("");
        genreField.setText("");
        languageField.setText("");
        lengthField.setText("");
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MovieRental());
    }
}