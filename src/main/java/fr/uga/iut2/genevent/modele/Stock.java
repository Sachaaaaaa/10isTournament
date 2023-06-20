package fr.uga.iut2.genevent.modele;

import java.io.Serializable;

/**
 * Cette classe représente un objet Stock qui contient des informations sur un produit stocké.
 */
public class Stock implements Serializable {
    private static final long serialVersionUID = 1L;
    private float prix;
    private String nom;
    private int quantite;

    /**
     * Constructeur de la classe Stock.
     *
     * @param prix     Le prix du produit.
     * @param nom      Le nom du produit.
     * @param quantite La quantité du produit en stock.
     */
    public Stock(float prix, String nom, int quantite){
        setPrix(prix);
        setNom(nom);
        setQuantite(quantite);
    }

    /**
     * Ajoute une quantité donnée au stock actuel.
     *
     * @param quantite La quantité à ajouter.
     */
    public void addQuantite(int quantite){
        this.quantite += quantite;
    }

    /**
     * Retourne le prix du produit.
     *
     * @return Le prix du produit.
     */
    public float getPrix() {
        return prix;
    }

    /**
     * Retourne le nom du produit.
     *
     * @return Le nom du produit.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne la quantité du produit en stock.
     *
     * @return La quantité du produit en stock.
     */
    public int getQuantite() {
        return quantite;
    }

    /**
     * Définit le prix du produit.
     *
     * @param prix Le prix du produit.
     */
    public void setPrix(float prix) {
        this.prix = prix;
    }

    /**
     * Définit le nom du produit.
     *
     * @param nom Le nom du produit.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Définit la quantité du produit en stock.
     *
     * @param quantite La quantité du produit en stock.
     */
    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}
