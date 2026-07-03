package com.gestionprojets.dao;

import com.gestionprojets.config.DatabaseConnection;
import com.gestionprojets.model.ChefProjet;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ChefProjetDAO {

    public ChefProjet authentifier(String email, String motDePasse) {

        String sql =
                "SELECT u.id, u.nom, u.prenom, c.email, c.motdepasse " +
                "FROM chefprojet c " +
                "JOIN utilisateur u ON c.id = u.id " +
                "WHERE c.email = ? AND c.motdepasse = ?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, email);
            statement.setString(2, motDePasse);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                ChefProjet chefProjet = new ChefProjet();

                // Attributs hérités de Utilisateur
                chefProjet.setId(result.getInt("id"));
                chefProjet.setNom(result.getString("nom"));
                chefProjet.setPrenom(result.getString("prenom"));

                // Attributs propres à ChefProjet
                chefProjet.setEmail(result.getString("email"));
                chefProjet.setMotDePasse(result.getString("motdepasse"));

                return chefProjet;
            }

        } catch (SQLException e) {
            System.out.println("Erreur d'authentification : " + e.getMessage());
        }

        return null;
    }
}