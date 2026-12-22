/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpFestivalCorrection;

/**
 *
 * @author brybry
 */
public class BilletJour extends Billet {

    //Propriétés
    private String jour;

    //Constructeur
    public BilletJour(String nom, int numero, String jour) {
        super(nom, numero);
        this.jour = jour;
    }

   
    
    
    //Méthodes
    @Override
    public boolean accesAutorise(String jour){
        //Si le jour passé en paramètre est le même que le jour du billet -> autorisé
        if(this.jour.equals(jour)){
            return true;
        }
        //Sinon non
        return false;
    }

    @Override
    public double prix() {
        // Si le jour du billet est samedi
        if (this.jour.equals("samedi")) {
            return 55;
        }
        //Sinon
        return 45;
    }

    @Override
    public String toString() {
        // Affiche le toString du parent + de l'enfant
        return super.toString() + " BilletJour{" + "jour=" + jour + '}';
    }
    
    

}
