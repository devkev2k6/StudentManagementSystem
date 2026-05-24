package sms.exception;

public class FacultyNotFoundException extends RuntimeException {
    public FacultyNotFoundException(String id) {
        super("Faculty not found with ID: " + id);
    }
}
