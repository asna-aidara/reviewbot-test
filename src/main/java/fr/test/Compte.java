package fr.test;

public class Compte {
    private double solde;

    public void retirer(double montant) {
        solde = solde - montant;
    }

    public boolean memeNom(String a, String b) {
        return a == b;
    }

    public int division(int a, int b) {
        return a / b;
    }
}
// test final
// test final
