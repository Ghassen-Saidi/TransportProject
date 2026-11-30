package transport;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/transportdb?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";  // Mot de passe vide par défaut avec XAMPP
    
    public static Connection getConnection() throws SQLException {
        try {
            // Charger le driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Établir une nouvelle connexion
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Connexion MySQL établie avec succès!");
            System.out.println("   Base de données: " + connection.getCatalog());
            
            return connection;
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver MySQL non trouvé!");
            System.err.println("   Assurez-vous que mysql-connector-j-8.4.0.jar est dans le classpath");
            throw new SQLException("Driver MySQL non trouvé", e);
        }
    }
    
    public static void testConnection() {
        System.out.println("=== Test de connexion à MySQL ===");
        System.out.println("URL: " + URL);
        System.out.println("User: " + USER);
        System.out.println("Password: " + (PASSWORD.isEmpty() ? "(vide)" : "*****"));
        
        try (Connection conn = getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("✅ Connexion réussie!");
                System.out.println("   Version MySQL: " + conn.getMetaData().getDatabaseProductVersion());
                System.out.println("   Pilote: " + conn.getMetaData().getDriverName());
            }
        } catch (SQLException e) {
            System.err.println("❌ Échec de connexion: " + e.getMessage());
            System.err.println("\nSolutions possibles:");
            System.err.println("1. Vérifiez que MySQL est démarré dans XAMPP");
            System.err.println("2. Vérifiez que le port 3306 est utilisé");
            System.err.println("3. Essayez avec mot de passe si configuré");
            System.err.println("4. Vérifiez le chemin du connecteur MySQL");
        }
    }
    
    public static void main(String[] args) {
        testConnection();
    }
}