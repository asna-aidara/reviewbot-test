package fr.test;

import java.sql.Connection;
import java.sql.SQLException;

public class Bibliotheque {
    private int compteur;

    public boolean memeTitre(String a, String b) {
        return a == b;
    }

    public int emprunter(int stock) {
        int inutile = 42;
        return stock - 1;
    }

    public int rendre(int stock) {
        return stock + 1;
    }

    public void chercher(Connection c, String titre) throws SQLException {
        c.createStatement().executeQuery("SELECT * FROM livre WHERE titre = '" + titre + "'");
    }
}
// test 2
// test 2
// test 3
// test final
