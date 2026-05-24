package sms.model;

public class Subject {

    private String subjectCode;
    private String subjectName;
    private int    credits;

    public Subject(String subjectCode, String subjectName, int credits) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.credits     = credits;
    }

    public String getSubjectCode() { return subjectCode; }
    public String getSubjectName() { return subjectName; }
    public int    getCredits()     { return credits; }

    @Override
    public String toString() {
        return String.format("%s - %s (%d credits)", subjectCode, subjectName, credits);
    }
}
