package com.company;
// Classe dérivée pour les articles électroménagers
class ArticleElectromenager extends Article implements VendableParPiece, SusceptibleEtreVenduEnSolde {
    int stock;

    // Constructeur
    public ArticleElectromenager(String nom, String fournisseur, double prixAchat, double prixVente) {
        super(nom, fournisseur, prixAchat, prixVente);
        this.stock = 0; // Au début, le stock est vide
    }

    // Méthode pour remplir le stock
    public double remplirStock(int quantite) {
        stock += quantite;
        return quantite * prixAchat;
    }

    // Méthode de vente par pièce
    @Override
    public double vendre(int quantite) {
        if (quantite <= stock) {
            stock -= quantite;
            return quantite * prixVente;
        } else {
            System.out.println("Stock insuffisant !");
            return 0;
        }
    }

    // Méthode pour lancer un solde
    @Override
    public void lancerSolde(double pourcentage) {
        prixVente -= prixVente * (pourcentage / 100);
    }

    // Méthode pour terminer le solde
    @Override
    public void terminerSolde(double pourcentage) {
        prixVente += prixVente * (pourcentage / 100);
    }

    // Méthode d'affichage des caractéristiques
    public void afficherCaracteristiques() {
        super.afficherCaracteristiques();
        System.out.println("Stock: " + stock);
    }
}