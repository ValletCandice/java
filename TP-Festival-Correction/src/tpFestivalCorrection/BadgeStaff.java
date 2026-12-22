/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpFestivalCorrection;

/**
 *
 * @author brybry
 */
public class BadgeStaff implements Scannable {

    //Propriétés
    private String nom;
    private String poste;

    //Constructeur
     public BadgeStaff(String nom, String poste) {
        this.nom = nom;
        this.poste = poste;
    }

    //Méthodes
    @Override
    public boolean accesAutorise(String jour) {
        return true;
    }

    @Override
    public String toString() {
        return "BadgeStaff{" + "nom=" + nom + ", poste=" + poste + '}';
    }

}
