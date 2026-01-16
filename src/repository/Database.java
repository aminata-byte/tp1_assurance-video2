package repository;

import java.sql.Connection;
import java.sql.DriverManager;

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
                if (conn == null) {
                    conn = DriverManager.getConnection(url, username, password);
                    System.out.println("Connecté");
                }
            } catch (Exception ex) {
                conn = null;
                System.out.print("Erreur");
            }

            return conn;
        }
    }

