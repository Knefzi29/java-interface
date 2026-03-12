package com.company;
// Classe dérivée pour les articles primeurs
class ArticlePrimeur extends Article implements VendableParKilogramme {
    double stock;

    // Constructeur
    public ArticlePrimeur(String nom, String fournisseur, double prixAchat, double prixVente) {
        super(nom, fournisseur, prixAchat, prixVente);
        this.stock = 0; // Au début, le stock est vide
    }

    // Méthode pour remplir le stock
    public double remplirStock(double quantite) {
        stock += quantite;
        return quantite * prixAchat;
    }

    // Méthode de vente par kilogramme
    @Override
    public double vendre(double quantite) {
        if (quantite <= stock) {
            stock -= quantite;
            return quantite * prixVente;
        } else {
            System.out.println("Stock insuffisant !");
            return 0;
        }
    }

    // Méthode d'affichage des caractéristiques
    public void afficherCaracteristiques() {
        super.afficherCaracteristiques();
        System.out.println("Stock: " + stock);
    }
}
