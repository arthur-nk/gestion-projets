package com.gestionprojets;

import com.gestionprojets.dao.ChefProjetDAO;
import com.gestionprojets.model.ChefProjet;

public class App {

    public static void main(String[] args) {

        ChefProjet chefProjet = new ChefProjet();

        chefProjet.setNom("Arthur");
        chefProjet.setPrenom("Lienou");
        chefProjet.setEmail("arthurchef@gmail.com");
        chefProjet.setMotDePasse("chef123");

        ChefProjetDAO chefProjetDAO = new ChefProjetDAO();

    
    }
}