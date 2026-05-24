package sms.util;

// Generates sequential IDs so the user never has to type them manually
public class IDGenerator {

    private static int studentCounter = 1000;
    private static int facultyCounter = 100;
    private static int subjectCounter = 1;

    private IDGenerator() {}

    public static String nextStudentId() {
        return "STU" + (++studentCounter);
    }

    public static String nextFacultyId() {
        return "FAC" + (++facultyCounter);
    }

    public static String nextSubjectCode(String prefix) {
        return prefix.toUpperCase() + String.format("%03d", subjectCounter++);
    }
}
