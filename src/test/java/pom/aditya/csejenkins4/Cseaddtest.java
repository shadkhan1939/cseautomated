package pom.aditya.csejenkins4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CseaddTest {

    Cseadd c = new Cseadd();

    @Test
    void testAdd() {
        int result = c.add(2, 3);
        assertEquals(5, result);
    }
    
    @Test
    void testMul() {
        int result = c.mul(2, 3);
        assertEquals(6, result);
    }
}