package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MathUtilsTest {

    @Test
    void testAdd() {
        assertEquals(15, Main.add(5, 10), "Phép cộng phải ra 15");
    }
}