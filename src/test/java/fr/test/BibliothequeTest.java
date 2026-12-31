package fr.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BibliothequeTest {
    @Test
    void emprunter() {
        assertEquals(4, new Bibliotheque().emprunter(5));
    }

    @Test
    void rendreFaux() {
        assertEquals(10, new Bibliotheque().rendre(5));
    }
}
