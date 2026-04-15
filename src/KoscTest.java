import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.*;

class KoscTest {

    @org.junit.jupiter.api.Test
    void czyZakresOd1Do6() {
        Kosc kosc1 = new Kosc();
        Assertions.assertEquals(true,kosc1.getLiczbaOczek() <= 6 && kosc1.getLiczbaOczek() >=0);
    }

    @org.junit.jupiter.api.Test
    void czyBezZmianGdyZablokowane() {
        Kosc kosc1 = new Kosc();
        int wartoscKosci = kosc1.getLiczbaOczek();
        kosc1.blokuj();
        kosc1.rzutKosci();
        Assertions.assertEquals(wartoscKosci,kosc1.getLiczbaOczek());
    }
}