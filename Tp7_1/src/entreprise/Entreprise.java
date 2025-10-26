package entreprise;

import entities.Employe;

public class Entreprise {
    private Employe[] employes;
    private int nb;

    public Entreprise() {
        employes = new Employe[4];
        nb = 0;
    }

    public void ajouterEmploye(Employe e) {
        if (nb == employes.length) {
            Employe[] temp = new Employe[employes.length * 2];
            System.arraycopy(employes, 0, temp, 0, employes.length);
            employes = temp;
        }
        employes[nb++] = e;
    }

    public void afficherPaie() {
        for (int i = 0; i < nb; i++) {
            System.out.println(employes[i]);
        }
    }

    public double masseSalariale() {
        double total = 0;
        for (int i = 0; i < nb; i++) {
            total += employes[i].calculerSalaire();
        }
        return total;
    }
}
