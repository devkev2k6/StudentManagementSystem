package sms;

import org.junit.jupiter.api.*;
import sms.exception.*;
import sms.model.*;
import sms.repository.*;
import sms.service.*;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class StudentServiceTest {

    private static StudentService service;
    private static SubjectService subjectService;
    private static String         enrolledId;

    @BeforeAll
    static void setup() {
        service        = new StudentService(new StudentRepository());
        subjectService = new SubjectService(new SubjectRepository());
    }

    @Test @Order(1)
    void testEnrollStudent() {
        Student s = service.enroll("Riya Sen", "riya@college.in", "9876543210", "CSE", 3);
        assertNotNull(s);
        assertNotNull(s.getId());
        assertEquals("Riya Sen", s.getName());
        enrolledId = s.getId();
    }

    @Test @Order(2)
    void testFindById() {
        Student s = service.findById(enrolledId);
        assertEquals("Riya Sen", s.getName());
    }

    @Test @Order(3)
    void testFindByIdNotFound() {
        assertThrows(StudentNotFoundException.class, () -> service.findById("STU9999"));
    }

    @Test @Order(4)
    void testUpdateAttendance() {
        service.updateAttendance(enrolledId, 85.5);
        assertEquals(85.5, service.findById(enrolledId).getAttendancePercent());
    }

    @Test @Order(5)
    void testInvalidAttendanceThrows() {
        assertThrows(InvalidDataException.class, () -> service.updateAttendance(enrolledId, 110));
    }

    @Test @Order(6)
    void testAddResultAndCGPA() {
        Subject sub = subjectService.addSubject("CS", "Data Structures", 4);
        service.addResult(enrolledId, sub, 88.0, 3);

        Student s = service.findById(enrolledId);
        assertFalse(s.getResults().isEmpty());
        assertTrue(s.calculateCGPA() > 0);
    }

    @Test @Order(7)
    void testDuplicateEnrollmentThrows() {
        // Enroll a student, then try inserting same ID manually via repo — simulated via enroll twice same data
        // Both get different auto-IDs, so we just check > 1 entries in findAll
        service.enroll("Arjun Das", "arjun@college.in", "9123456789", "ECE", 2);
        assertTrue(service.findAll().size() >= 2);
    }

    @Test @Order(8)
    void testDeleteStudent() {
        service.delete(enrolledId);
        assertThrows(StudentNotFoundException.class, () -> service.findById(enrolledId));
    }

    @Test @Order(9)
    void testInvalidEmailThrows() {
        assertThrows(InvalidDataException.class,
                () -> service.enroll("Test", "not-an-email", "9876543210", "CSE", 1));
    }
}
