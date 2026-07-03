package com.gestionprojets.dao;

import com.gestionprojets.config.DatabaseConnection;
import com.gestionprojets.model.Tache;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TacheDAO {

    public void ajouterTache(Tache tache) {

        String sql = "INSERT INTO tache "
           + "(titre, priorite, projet_id, technicien_id, statut_id) "
           + "VALUES (?, ?, ?, ?, ?)";
        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, tache.getTitre());
            statement.setString(2, tache.getPriorite());

            // Valeurs temporaires pour le test
            statement.setInt(3, 2); // projet_id
            statement.setInt(4, 1); // technicien_id
            statement.setInt(5, 1); // statut_id

            statement.executeUpdate();

            System.out.println("Tâche ajoutée avec succès.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout de la tâche : "
                    + e.getMessage());
        }
    }
public void mettreAJourStatut(int idTache, int idStatut) {

    String sql = "UPDATE tache SET statut_id = ? WHERE id = ?";

    try (
        Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)
    ) {

        statement.setInt(1, idStatut);
        statement.setInt(2, idTache);

        int lignesModifiees = statement.executeUpdate();

        if (lignesModifiees > 0) {
            System.out.println("Statut de la tâche mis à jour avec succès.");
        } else {
            System.out.println("Aucune tâche trouvée avec cet identifiant.");
        }

    } catch (SQLException e) {
        System.out.println("Erreur lors de la mise à jour du statut : "
                + e.getMessage());
    }
}
}

