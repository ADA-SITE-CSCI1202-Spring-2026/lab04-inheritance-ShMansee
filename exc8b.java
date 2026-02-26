public class exc8b extends exc8 {

    private String department;
    private String courses;

    public exc8b(String firstName, String lastName, String gender,
                   String department, String courses) {
        super(firstName, lastName, gender);
        this.department = department;
        this.courses = courses;
    }


    public String getDepartment() {
        return department;
    }

    public String getCourses() {
        return courses;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setCourses(String courses) {
        this.courses = courses;
    }

    public String toString() {
        return super.toString() + ", Department: " + department + ", Courses: " + courses;
    }

    public boolean equals(exc8b t) {
        if (t == null)
            return false;
        return super.equals(t)
                && department.equals(t.department)
                && courses.equals(t.courses);
    }
}