package com.company;
// Classe de base pour un article
class Article  {
    String nom;
    String fournisseur;
    double prixAchat;
    double prixVente;

    // Constructeur
    public Article(String nom, String fournisseur, double prixAchat, double prixVente) {
        this.nom = nom;
        this.fournisseur = fournisseur;
        this.prixAchat = prixAchat;
        this.prixVente = prixVente;
    }

    // Méthode pour calculer le taux de rendement
    public double calculerTauxRendement() {
        return (prixVente - prixAchat) / prixAchat;
    }

    // Méthode d'affichage des caractéristiques de l'article
    public void afficherCaracteristiques() {
        System.out.println("Nom: " + nom);
        System.out.println("Fournisseur: " + fournisseur);
        System.out.println("Prix d'achat: " + prixAchat);
        System.out.println("Prix de vente: " + prixVente);
        System.out.println("Rendement: " + calculerTauxRendement());
    }
}