import java.util.Date;

public class GradingGroup {
    private Student student1;
    private Student student2;
    private Date evaluationDate;
    private int evaluationLabNo;

    
    // No-arg constructor
    public GradingGroup() {}

    // Constructor with all parameters
    public GradingGroup(Student student1, Student student2, Date evaluationDate, int evaluationLabNo) {
        this.student1 = student1;
        this.student2 = student2;
        this.evaluationDate = evaluationDate;
        this.evaluationLabNo = evaluationLabNo;
    }
    
    public Student getStudent1() {
        return student1;
    }
    public void setStudent1(Student student1) {
        this.student1 = student1;
    }
    public Student getStudent2() {
        return student2;
    }
    public void setStudent2(Student student2) {
        this.student2 = student2;
    }
    
    public Date getEvaluationDate() {
        return evaluationDate;
    }
    public void setEvaluationDate(Date evaluationDate) {
        this.evaluationDate = evaluationDate;
    }
    
    public int getEvaluationLabNo() {
        return evaluationLabNo;
    }
    public void setEvaluationLabNo(int evaluationLabNo) {
        this.evaluationLabNo = evaluationLabNo;
    }
    public String toString() {
        return ("Student 1("+student1.getStudentID() +") and "  + 
                " student 2 (" + student2.getStudentID() +
                ") have their evaluation on " + evaluationDate +
                " where they will evaluate lab #" +evaluationLabNo);
    }
}
