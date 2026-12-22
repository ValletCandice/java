/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpFestivalCorrection;

/**
 *
 * @author brybry
 */
public abstract class Billet implements Scannable {

    //Propriétés
    private String nom;
    private int numero;

    //Constructeur
    public Billet(String nom, int numero) {
        this.nom = nom;
        this.numero = numero;
    }

    //Méthodes
    public String getNom() {
        return nom;
    }

    public abstract double prix();

    @Override
    public String toString() {
        return "Billet{"
                + "nom=" + nom
                + ", numero=" + numero
                + ", prix=" + prix()
                + '}';
    }

}



