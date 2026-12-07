import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KalkulatorTest {

    @Test
    void testPrzeliczNaSystemDziesietnyJezeliZSystemuDwojkowego() {
        Assertions.assertEquals(22, Kalkulator.przeliczNaSystemDziesietny("10110", 2));
    }
    @Test
    void testPrzeliczNaSystemDziesietnyJezeliZSystemuDziesietnego() {
        Assertions.assertEquals(25, Kalkulator.przeliczNaSystemDziesietny("25", 10));
    }
    @Test
    void testPrzeliczNaSystemDziesietnyJezeliZSystemuSzesnastkowego() {
        Assertions.assertEquals(162, Kalkulator.przeliczNaSystemDziesietny("A2", 16));
    }

    @Test
    void testPrzeliczZSystemuDzisietnegoJezeliNaSystemDwojkowy() {
        Assertions.assertEquals("10110", Kalkulator.przeliczZSystemuDzisietnego(22, 2));
    }

    @Test
    void testPrzeliczZSystemuDzisietnegoJezeliNaSystemDziesietny() {
        Assertions.assertEquals("25", Kalkulator.przeliczZSystemuDzisietnego(25, 10));
    }

    @Test
    void testPrzeliczZSystemuDzisietnegoJezeliNaSystemSzesnastkowy() {
        Assertions.assertEquals("A2", Kalkulator.przeliczZSystemuDzisietnego(162, 16));
    }
}