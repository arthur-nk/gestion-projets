package com.gestionprojets.dao;

import com.gestionprojets.config.DatabaseConnection;
import com.gestionprojets.model.Utilisateur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class UtilisateurDAO {

    public void ajouterUtilisateur(Utilisateur utilisateur) {

        String sql =
                "INSERT INTO utilisateur(nom, prenom) VALUES (?, ?)";

        try (
                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, utilisateur.getNom());
            statement.setString(2, utilisateur.getPrenom());

            statement.executeUpdate();

            System.out.println("Utilisateur ajouté avec succès.");

        } catch (SQLException e) {

            System.out.println(
                    "Erreur : " + e.getMessage()
            );
        }
    }
}