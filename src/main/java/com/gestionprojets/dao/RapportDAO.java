package com.gestionprojets.dao;

import com.gestionprojets.config.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RapportDAO {

    public void genererRapport(int idProjet) {

        String sql =
                "SELECT " +
                "p.nom AS projet, " +
                "u.nom AS chef_nom, " +
                "u.prenom AS chef_prenom, " +
                "COUNT(t.id) AS total, " +
                "SUM(CASE WHEN s.libelle = 'TERMINE' THEN 1 ELSE 0 END) AS terminees, " +
                "SUM(CASE WHEN s.libelle = 'EN_COURS' THEN 1 ELSE 0 END) AS encours, " +
                "SUM(CASE WHEN s.libelle = 'EN_ATTENTE' THEN 1 ELSE 0 END) AS attente, " +
                "SUM(CASE WHEN s.libelle = 'SUSPENDUE' THEN 1 ELSE 0 END) AS suspendues " +
                "FROM projet p " +
                "JOIN chefprojet cp ON p.chefprojet_id = cp.id " +
                "JOIN utilisateur u ON cp.id = u.id " +
                "LEFT JOIN tache t ON p.id = t.projet_id " +
                "LEFT JOIN statut s ON t.statut_id = s.id " +
                "WHERE p.id = ? " +
                "GROUP BY p.id";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, idProjet);

            ResultSet result = statement.executeQuery();

            if (result.next()) {

                int total = result.getInt("total");
                int terminees = result.getInt("terminees");

                double avancement = (total == 0)
                        ? 0
                        : ((double) terminees / total) * 100;

                System.out.println("\n===== RAPPORT DU PROJET =====");
                System.out.println("Projet : " + result.getString("projet"));
                System.out.println("Chef de projet : "
                        + result.getString("chef_nom") + " "
                        + result.getString("chef_prenom"));

                System.out.println("Total tâches : " + total);
                System.out.println("Terminées : " + terminees);
                System.out.println("En cours : " + result.getInt("encours"));
                System.out.println("En attente : " + result.getInt("attente"));
                System.out.println("Suspendues : " + result.getInt("suspendues"));

                System.out.println("Avancement : " + avancement + "%");
                System.out.println("===============================");
            }

        } catch (SQLException e) {
            System.out.println("Erreur rapport : " + e.getMessage());
        }
    }
}