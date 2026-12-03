package demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ToutCasseTest {
    @Test
    void sommeQuiEchoue() {
        assertEquals(100, new ToutCasse().somme(1));   // JUnit : échoue (4 attendu)
    }

    @Test
    void sommeQuiPasse() {
        assertEquals(4, new ToutCasse().somme(1));     // JaCoCo : couvre une partie du code
    }
}
