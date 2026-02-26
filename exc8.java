public class exc8 {

    private String firstName;
    private String lastName;
    private String gender;


    public exc8(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGender() {
        return gender;
    }


    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }


    public String toString() {
        return firstName + " " + lastName + " (" + gender + ")";
    }


    public boolean equals(exc8 p) {
        if (p == null)
            return false;

        return firstName.equals(p.firstName)
                && lastName.equals(p.lastName)
                && gender.equals(p.gender);
    }
}