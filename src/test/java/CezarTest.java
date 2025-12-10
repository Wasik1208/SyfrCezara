package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CezarTest {

    @Test
    public void testDanePodstawowe() {
        Cezar c = new Cezar("abc", 3);
        String wynik = c.szyfruj();
        assertEquals("def", wynik);
    }

    @Test
    public void testZawijanieAlfabetu() {
        Cezar c = new Cezar("xyz", 3);
        String wynik = c.szyfruj();
        assertEquals("abc", wynik);
    }

    @Test
    public void testOdszyfrowanieKluczUjemny() {
        Cezar c = new Cezar("def", -3);
        String wynik = c.szyfruj();
        assertEquals("abc", wynik);
    }

    @Test
    public void testKluczWiekszyNizAlfabet() {
        Cezar c = new Cezar("abc", 29);
        String wynik = c.szyfruj();
        assertEquals("def", wynik);
    }

    @Test
    public void testSpacjaWTekscie() {
        Cezar c = new Cezar("ab cd", 2);
        String wynik = c.szyfruj();
        assertEquals("cd ef", wynik);
    }
}
