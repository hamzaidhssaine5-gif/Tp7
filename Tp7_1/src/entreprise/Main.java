package entreprise;

import entities.EmployeHoraire;
import entities.EmployeSalarie;
import entities.Vendeur;

public class Main {
    public static void main(String[] args) {
        Entreprise e = new Entreprise();

        e.ajouterEmploye(new EmployeHoraire("Ali", "Ben", 50, 160));
        e.ajouterEmploye(new EmployeSalarie("Sara", "Lah", 8000));
        e.ajouterEmploye(new Vendeur("Khalid", "Omar", 7000, 1500));

        e.afficherPaie();
        System.out.println("Masse salariale totale: " + e.masseSalariale() + " DH");
    }
}
