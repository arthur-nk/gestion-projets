package com.gestionprojets.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/gestion_projets";

    private static final String USER = "admin";

    private static final String PASSWORD = "admin123";

    public static Connection getConnection() {

        try {
            Connection connection =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD
                    );

            System.out.println("Connexion à MySQL réussie.");

            return connection;

        } catch (SQLException e) {

            System.out.println(
                    "Erreur de connexion : "
                    + e.getMessage()
            );

            return null;
        }
    }
}
    

