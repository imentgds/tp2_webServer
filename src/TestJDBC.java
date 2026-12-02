import java.sql.*;

public class TestJDBC {

    static final String URL  = "jdbc:mysql://localhost:3306/isimm_lab2"
            + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    static final String USER = "root";
    static final String PASS = "Azerty1";

    public static void main(String[] args) {
        Connection con = null;
        Statement st = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            // 1. Chargement du driver (optionnel avec JDBC 4+)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Connexion
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Connexion réussie !");

            // 3. SELECT * avec Statement
            System.out.println("\n--- Tous les étudiants ---");
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("section") + " | "
                        + rs.getDouble("grade"));
            }
            rs.close();

            // 4. PreparedStatement : section GL
            System.out.println("\n--- Étudiants de la section GL ---");
            ps = con.prepareStatement("SELECT * FROM students WHERE section = ?");
            ps.setString(1, "GL");
            rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("section") + " | "
                        + rs.getDouble("grade"));
            }
            rs.close();
            ps.close();

            // 5. INSERT
            ps = con.prepareStatement(
                    "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)");
            ps.setString(1, "Nour");
            ps.setString(2, "GL");
            ps.setDouble(3, 13.5);
            int n = ps.executeUpdate();
            System.out.println("\nINSERT : " + n + " ligne(s) affectée(s)");
            ps.close();

            // 6. UPDATE
            ps = con.prepareStatement("UPDATE students SET grade = ? WHERE name = ?");
            ps.setDouble(1, 16.0);
            ps.setString(2, "Sarra");
            n = ps.executeUpdate();
            System.out.println("UPDATE : " + n + " ligne(s) affectée(s)");
            ps.close();

            // 7. DELETE
            ps = con.prepareStatement("DELETE FROM students WHERE name = ?");
            ps.setString(1, "Nour");
            n = ps.executeUpdate();
            System.out.println("DELETE : " + n + " ligne(s) affectée(s)");
            ps.close();

            // 8. Vérification finale
            System.out.println("\n--- Contenu final de la table ---");
            rs = st.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("section") + " | "
                        + rs.getDouble("grade"));
            }

        } catch (ClassNotFoundException e) {
            System.err.println("Driver introuvable : " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Erreur SQL : " + e.getMessage());
        } finally {
            // Fermeture des ressources (ordre inverse de création)
            try { if (rs  != null) rs.close();  } catch (SQLException e) { e.printStackTrace(); }
            try { if (st  != null) st.close();  } catch (SQLException e) { e.printStackTrace(); }
            try { if (ps  != null) ps.close();  } catch (SQLException e) { e.printStackTrace(); }
            try { if (con != null) con.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}