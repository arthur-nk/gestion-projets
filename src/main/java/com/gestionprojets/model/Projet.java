package com.gestionprojets.model;

public class Projet {

    private int id;
    private String nom;
    private double pourcentageAvancement;

    public Projet() {
    }

    public Projet(int id, String nom, double pourcentageAvancement) {
        this.id = id;
        this.nom = nom;
        this.pourcentageAvancement = pourcentageAvancement;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getPourcentageAvancement() {
        return pourcentageAvancement;
    }

    public void setPourcentageAvancement(double pourcentageAvancement) {
        this.pourcentageAvancement = pourcentageAvancement;
    }

    public void creerProjet() {
    }

    public void modifierProjet() {
    }

    public void supprimerProjet() {
    }

    public void calculerAvancement() {
    }
}