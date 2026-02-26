public class exc8c extends exc8 {

    private String studentId;

    public exc8c(String firstName, String lastName, String gender, String studentId) {
        super(firstName, lastName, gender);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String toString() {
        return super.toString() + ", StudentId: " + studentId;
    }

    public boolean equals(exc8c s) {
        if (s == null)
            return false;

        return super.equals(s) && studentId.equals(s.studentId);
    }
}