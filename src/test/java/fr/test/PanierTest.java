package fr.test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PanierTest {
    @Test
    public void totalVide() {
        assertEquals(0.0, new Panier().total());
    }

    @Test
    public void totalDeuxPrix() {
        var panier = new Panier();
        panier.ajouter(10);
        panier.ajouter(5);
        assertEquals(20.0, panier.total());
    }
}
