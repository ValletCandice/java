/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpFestivalCorrection;

/**
 *
 * @author brybry
 */
public class Pass3Jours extends Billet {

    //Propriétés
    private boolean avecCamping = false;

    //Constructeur
    public Pass3Jours(String nom, int numero, boolean avecCamping) {
        super(nom, numero);
        this.avecCamping = avecCamping;
    }

    //Méthodes
    public void ajouterCamping() {
        this.avecCamping = true;
    }

    @Override
    public boolean accesAutorise(String jour) {
        return true;
    }

    @Override
    public double prix() {
        int prixReel = 120;

        if (this.avecCamping) {
            prixReel += 30;
        }

        return prixReel;
    }

    @Override
    public String toString() {
        return super.toString() + " Pass3Jours{" + "avecCamping=" + avecCamping + '}';
    }

}
