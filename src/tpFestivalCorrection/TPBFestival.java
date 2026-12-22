/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tpFestivalCorrection;

/**
 *
 * @author brybry
 */
public class TPBFestival {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        /********************************
         *  PARTIE 1 : Classe abstraite
         ********************************/
        
        //billet journée n° 1 de Lina, pour le vendredi
        BilletJour billet1 = new BilletJour("Lina", 1, "vendredi");
        //billet journée n° 2 de Tom, pour le samedi
        BilletJour billet2 = new BilletJour("Tom", 2, "samedi");
        //pass 3 jours n° 3 de Sarah, sans camping
        Pass3Jours billet3 = new Pass3Jours("Sarah", 3, false);
        //pass 3 jours n° 4 de Malo, avec camping
        Pass3Jours billet4 = new Pass3Jours("Malo", 4, true);
        
        /********************************
         *  PARTIE 2 : Polymorphisme
         ********************************/
        
        Festival monFestival = new Festival("Rock en Plaine");
        monFestival.vendre(billet1);
        monFestival.vendre(billet2);
        monFestival.vendre(billet3);
        monFestival.vendre(billet4);
        
        System.out.println(monFestival);
        System.out.println(monFestival.recette());
        
        
        /********************************
         *  PARTIE 3 : Interface
         ********************************/
        
        Scannable[] test = new Scannable[4];
        test[0] = billet1;
        test[1] = billet2;
        test[2] = billet4;
        test[3] = new BadgeStaff("Karim", "Barman");
        
        int numero = 1;

for (Scannable scannable : test) {
    if (scannable.accesAutorise("samedi")) {
        System.out.println("Élément " + numero + " : accès autorisé");
    } else {
        System.out.println("Élément " + numero + " : accès refusé");
    }
    numero++;
}
        

    }

}
