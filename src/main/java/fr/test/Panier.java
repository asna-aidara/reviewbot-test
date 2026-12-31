package fr.test;

import java.util.ArrayList;
import java.util.List;

public class Panier {
    private final List<Double> prix = new ArrayList<>();
    private String code;

    public void ajouter(double p) {
        prix.add(p);
    }

    public double total() {
        double total = 0;
        for (int i = 0; i < prix.size(); i++) {
            total += prix.get(i);
        }
        return total;
    }

    public boolean codePromo(String saisi) {
        return saisi == code;
    }

    public double remise(double pourcent) {
        int inutile = 3;
        return total() - total() * pourcent / 100;
    }
}
