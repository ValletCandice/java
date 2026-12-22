/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpFestivalCorrection;

import java.util.Arrays;

/**
 *
 * @author brybry
 */
public class Festival {

    //Propriétés
    private String nom;
    private Billet[] listeBillets = new Billet[10];
    private int compteurBillets = 0;

    //Constructeur
    public Festival(String nom) {
        this.nom = nom;
    }

    //Méthodes
    public void vendre(Billet b) {
        // On check si le compteur de billet n'est pas hors des limites du tableau (10)
        if (compteurBillets >= 10) {
            System.out.println("Impossible d'ajouter le billet");
            return;
        }
        // On ajoute le billet
        listeBillets[compteurBillets] = b;
        // On augmente le compteur
        compteurBillets = compteurBillets + 1;
    }
    
    public double recette(){
        // On part de total = 0
        double total = 0;
        
        // On boucle sur la liste des billets
        for (int i = 0; i < listeBillets.length; i++) {
            // On récupère le billet à l'index i
            Billet billetActuel = listeBillets[i];
            // On vérifie que le billet existe bien
            if(billetActuel != null){
                // On ajoute son prix au total
                total = total + billetActuel.prix();
            }
        }
        
        return total;
    }

    @Override
    public String toString() {
        return "Festival{"
                + "nom=" + nom
                + ", listeBillets=" + Arrays.toString(listeBillets)
                + '}';
    }

}
