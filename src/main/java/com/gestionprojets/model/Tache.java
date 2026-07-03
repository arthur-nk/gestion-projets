package com.gestionprojets.model;

public class Tache {

    private int id;
    private String titre;
    private String priorite;

    public Tache() {
    }

    public Tache(int id, String titre, String priorite) {
        this.id = id;
        this.titre = titre;
        this.priorite = priorite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getPriorite() {
        return priorite;
    }

    public void setPriorite(String priorite) {
        this.priorite = priorite;
    }

    public void creerTache() {
    }

    public void modifierTache() {
    }

    public void mettreAJourEtat() {
    }
}