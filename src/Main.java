package com.company;

public class Main {

    public static void main(String[] args) {
	// write your code here
        // Création du magasin avec 2 électroménagers et 2 primeurs
        Magasin magasin = new Magasin(2, 2);

        // Création d'articles électroménagers
        ArticleElectromenager frigo = new ArticleElectromenager("Frigo", "Fournisseur1", 200, 500);
        ArticleElectromenager laveLinge = new ArticleElectromenager("Lave-linge", "Fournisseur2", 300, 700);

        // Remplir le stock
        magasin.electromenagers[0] = frigo;
        magasin.electromenagers[1] = laveLinge;

        frigo.remplirStock(10);
        laveLinge.remplirStock(5);

        // Création d'articles primeurs
        ArticlePrimeur pomme = new ArticlePrimeur("Pomme", "Fournisseur3", 1, 2);
        ArticlePrimeur banane = new ArticlePrimeur("Banane", "Fournisseur4", 1.5, 3);

        // Remplir le stock
        magasin.primeurs[0] = pomme;
        magasin.primeurs[1] = banane;

        pomme.remplirStock(50);
        banane.remplirStock(30);

        // Vente d'articles
        magasin.revenus += frigo.vendre(5);  // Vente de 5 frigos
        magasin.revenus += pomme.vendre(20); // Vente de 20 pommes

        // Afficher l'état du magasin
        magasin.afficherEtat();
    }
    }
