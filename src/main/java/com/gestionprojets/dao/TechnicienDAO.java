package com.gestionprojets.dao;

import com.gestionprojets.config.DatabaseConnection;
import com.gestionprojets.model.Technicien;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TechnicienDAO {

    public Technicien authentifier(String email, String motDePasse) {

        String sql =
                "SELECT u.id, u.nom, u.prenom, t.email, t.motdepasse " +
                "FROM technicien t " +
                "JOIN utilisateur u ON t.id = u.id " +
                "WHERE t.email = ? AND t.motdepasse = ?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, email);
            statement.setString(2, motDePasse);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                Technicien technicien = new Technicien();

                // attributs hérités de Utilisateur
                technicien.setId(result.getInt("id"));
                technicien.setNom(result.getString("nom"));
                technicien.setPrenom(result.getString("prenom"));

                // attributs propres au Technicien
                technicien.setEmail(result.getString("email"));
                technicien.setMotDePasse(result.getString("motdepasse"));

                return technicien;
            }

        } catch (SQLException e) {
            System.out.println("Erreur d'authentification : " + e.getMessage());
        }

        return null;
    }
}