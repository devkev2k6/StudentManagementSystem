package sms.model;

public enum Grade {
    A_PLUS("A+", 10.0),
    A("A",   9.0),
    B_PLUS("B+", 8.0),
    B("B",   7.0),
    C_PLUS("C+", 6.0),
    C("C",   5.0),
    D("D",   4.0),
    F("F",   0.0);

    private final String label;
    private final double gradePoint;

    Grade(String label, double gradePoint) {
        this.label      = label;
        this.gradePoint = gradePoint;
    }

    public String getLabel()       { return label; }
    public double getGradePoint()  { return gradePoint; }

    // Convert a percentage score to a Grade
    public static Grade fromScore(double score) {
        if (score >= 90) return A_PLUS;
        if (score >= 80) return A;
        if (score >= 70) return B_PLUS;
        if (score >= 60) return B;
        if (score >= 50) return C_PLUS;
        if (score >= 40) return C;
        if (score >= 33) return D;
        return F;
    }

    @Override
    public String toString() { return label; }
}
