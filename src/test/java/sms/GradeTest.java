package sms;

import org.junit.jupiter.api.Test;
import sms.model.Grade;

import static org.junit.jupiter.api.Assertions.*;

class GradeTest {

    @Test
    void testGradeFromScore() {
        assertEquals(Grade.A_PLUS, Grade.fromScore(95));
        assertEquals(Grade.A,      Grade.fromScore(80));
        assertEquals(Grade.B_PLUS, Grade.fromScore(70));
        assertEquals(Grade.F,      Grade.fromScore(20));
        assertEquals(Grade.D,      Grade.fromScore(33));
    }

    @Test
    void testGradePoints() {
        assertEquals(10.0, Grade.A_PLUS.getGradePoint());
        assertEquals(0.0,  Grade.F.getGradePoint());
    }
}
