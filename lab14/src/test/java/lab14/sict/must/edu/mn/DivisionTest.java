package lab14.sict.must.edu.mn;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DivisionTest {

    @Test
    void testDivideNormally() {
        Division division = new Division();
        assertEquals(5, division.divide(10, 2));
    }

    @Test
    void testDivideByZeroThrowsException() {
        Division division = new Division();
        assertThrows(IllegalArgumentException.class, () -> division.divide(10, 0));
    }
}
