package com.gestionprojets.dao;

import com.gestionprojets.config.DatabaseConnection;
import com.gestionprojets.model.Projet;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProjetDAO {

    public void ajouterProjet(Projet projet) {

        String sql =
                "INSERT INTO projet(nom, pourcentage_avancement, chefprojet_id) VALUES (?, ?, ?)";

        try (
                Connection connection = DatabaseConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, projet.getNom());
            statement.setDouble(2, projet.getPourcentageAvancement());

            /*
             * Pour l'instant nous utilisons l'identifiant 1
             * correspondant au chef de projet créé dans la base.
             */
            statement.setInt(3, 1);

            statement.executeUpdate();

            System.out.println("Projet ajouté avec succès.");

        } catch (SQLException e) {

            System.out.println(
                    "Erreur lors de l'ajout du projet : "
                            + e.getMessage()
            );
        }
    }
public double calculerAvancement(int idProjet) {

    String sql =
            "SELECT " +
            "COUNT(*) AS total, " +
            "SUM(CASE WHEN statut_id = 3 THEN 1 ELSE 0 END) AS terminees " +
            "FROM tache WHERE projet_id = ?";

    try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
    ) {

        statement.setInt(1, idProjet);

        ResultSet result = statement.executeQuery();

        if (result.next()) {

            int total = result.getInt("total");
            int terminees = result.getInt("terminees");

            if (total == 0) {
                return 0;
            }

            return ((double) terminees / total) * 100;
        }

    } catch (SQLException e) {
        System.out.println("Erreur : " + e.getMessage());
    }

    return 0;
}public void genererRapport(int idProjet) {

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

            double avancement = total == 0
                    ? 0
                    : ((double) terminees / total) * 100;

            System.out.println("\n===== RAPPORT DU PROJET =====");
            System.out.println();
            System.out.println("Projet : "
                    + result.getString("projet"));

            System.out.println("Chef de projet : "
                    + result.getString("chef_nom")
                    + " "
                    + result.getString("chef_prenom"));

            System.out.println();
            System.out.println("Nombre total de tâches : " + total);
            System.out.println("Tâches terminées : " + terminees);
            System.out.println("Tâches en cours : "
                    + result.getInt("encours"));
            System.out.println("Tâches en attente : "
                    + result.getInt("attente"));
            System.out.println("Tâches suspendues : "
                    + result.getInt("suspendues"));

            System.out.println();
            System.out.println("Avancement global : "
                    + avancement + "%");

            System.out.println();
            System.out.println("=============================");
        }

    } catch (SQLException e) {
        System.out.println("Erreur lors de la génération du rapport : "
                + e.getMessage());
    }
}}