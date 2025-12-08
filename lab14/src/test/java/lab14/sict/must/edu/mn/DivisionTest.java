package lab14.sict.must.edu.mn;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DivisionTest {

    @Test
    void testDivideNormally() {
        Division division = new Division();
        assertEquals(2.0, division.divide(4.0, 2.0), "Normal division 2");
    }

    @Test
    void testDivideByZeroThrowsException() {
        Division division = new Division();
        assertThrows(IllegalArgumentException.class, () -> division.divide(4.0, 0.0),
                "tegeer huvaah uyd exception garah");
    }
}
