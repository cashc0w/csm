
public class Student {
    private int studentID;
    private String lastName;
    private String firstName;
    private int scoreSelfLatest;
    private int scoreProvidedLatest;
    private String commentsReceivedLatest;
    private String commentsProvidedLatest;
    
    public Student() {}

    // Constructor with all parameters
    public Student(int studentID, String lastName, String firstName,
                   int scoreSelfLatest, int scoreProvidedLatest,
                   String commentsReceivedLatest, String commentsProvidedLatest) {
        this.studentID = studentID;
        this.lastName = lastName;
        this.firstName = firstName;
        this.scoreSelfLatest = scoreSelfLatest;
        this.scoreProvidedLatest = scoreProvidedLatest;
        this.commentsReceivedLatest = commentsReceivedLatest;
        this.commentsProvidedLatest = commentsProvidedLatest;
    }
    
    public int getStudentID() {
        return studentID;
    }
    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public int getScoreSelfLatest() {
        return scoreSelfLatest;
    }
    public void setScoreSelfLatest(int scoreSelfLatest) {
        this.scoreSelfLatest = scoreSelfLatest;
    }
    public int getScoreProvidedLatest() {
        return scoreProvidedLatest;
    }
    public void setScoreProvidedLatest(int scoreProvidedLatest) {
        this.scoreProvidedLatest = scoreProvidedLatest;
    }
    public String getCommentsReceivedLatest() {
        return commentsReceivedLatest;
    }
    public void setCommentsReceivedLatest(String commentsReceivedLatest) {
        this.commentsReceivedLatest = commentsReceivedLatest;
    }
    public String getCommentsProvidedLatest() {
        return commentsProvidedLatest;
    }
    public void setCommentsProvidedLatest(String commentsProvidedLatest) {
        this.commentsProvidedLatest = commentsProvidedLatest;
    }
    public String toString() {
        return ("Student "+ studentID +", " + firstName + " "+lastName  + 
                ". Latest self score: " + scoreSelfLatest +
                ", latest score provided: " + scoreProvidedLatest +
                ", latest comment received: " + commentsReceivedLatest +
                ", latest comment provided: " + commentsProvidedLatest);
    }
}

