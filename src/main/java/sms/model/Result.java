package sms.model;

// Stores the score and computed grade for one subject in one semester
public class Result {

    private Subject subject;
    private double  score;       // marks out of 100
    private Grade   grade;
    private int     semester;

    public Result(Subject subject, double score, int semester) {
        this.subject  = subject;
        this.score    = score;
        this.semester = semester;
        this.grade    = Grade.fromScore(score);
    }

    public Subject getSubject()  { return subject; }
    public double  getScore()    { return score; }
    public Grade   getGrade()    { return grade; }
    public int     getSemester() { return semester; }

    @Override
    public String toString() {
        return String.format("Sem %d | %-30s | Score: %5.1f | Grade: %s (%.1f)",
                semester, subject.getSubjectName(), score, grade.getLabel(), grade.getGradePoint());
    }
}
