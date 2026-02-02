package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    private final String server = "localhost";
    private final String username = "postgres";
    private final String password = "passer";
    private final String bd = "gestion_assurance_revision";
    private final String url = "jdbc:postgresql://" + server + ":5432/" + bd;

    private Connection conn = null;

    public Connection getConnection() {
        try {
            // Chargement du driver PostgreSQL
            Class.forName("org.postgresql.Driver");

            // Singleton : on ne crée la connexion que si elle n'existe pas déjà
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(url, username, password);
                System.out.println("✅ Connexion réussie à la base de données !");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver PostgreSQL introuvable !");
            e.printStackTrace();
            conn = null;
        } catch (SQLException e) {
            System.err.println("❌ Erreur de connexion à la base de données !");
            System.err.println("URL: " + url);
            System.err.println("User: " + username);
            e.printStackTrace();
            conn = null;
        }

        return conn;
    }
}