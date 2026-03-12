package com.company;
// Classe pour le magasin
class Magasin {
    double depenses;
    double revenus;
    ArticleElectromenager[] electromenagers;
    ArticlePrimeur[] primeurs;

    // Constructeur
    public Magasin(int tailleElectromenagers, int taillePrimeurs) {
        this.electromenagers = new ArticleElectromenager[tailleElectromenagers];
        this.primeurs = new ArticlePrimeur[taillePrimeurs];
        this.depenses = 0;
        this.revenus = 0;
    }

    // Méthode d'affichage de l'état du magasin
    public void afficherEtat() {
        System.out.println("Dépenses: " + depenses);
        System.out.println("Revenus: " + revenus);
        System.out.println("Electroménagers:");
        for (ArticleElectromenager ae : electromenagers) {
            ae.afficherCaracteristiques();
        }
        System.out.println("Primeurs:");
        for (ArticlePrimeur ap : primeurs) {
            ap.afficherCaracteristiques();
        }
    }

    // Méthode pour calculer le taux de rendement global du magasin
    public double calculerTauxRendementGlobal() {
        return (revenus - depenses) / depenses;
    }
}
