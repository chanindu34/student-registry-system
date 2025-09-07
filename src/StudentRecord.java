class StudentRecord {
    private int studentId;
    private String fullName;
    private String emailAddress;
    private int studentAge;
    private String department;

    // Default constructor
    public StudentRecord() {}

    // Constructor without ID
    public StudentRecord(String fullName, String emailAddress, int studentAge, String department) {
        this.fullName = fullName;
        this.emailAddress = emailAddress;
        this.studentAge = studentAge;
        this.department = department;
    }

    // Constructor with ID
    public StudentRecord(int studentId, String fullName, String emailAddress, int studentAge, String department) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.emailAddress = emailAddress;
        this.studentAge = studentAge;
        this.department = department;
    }

    // Getter and Setter methods
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public int getStudentAge() {
        return studentAge;
    }

    public void setStudentAge(int studentAge) {
        this.studentAge = studentAge;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return String.format("Student ID: %d | Full Name: %s | Email: %s | Age: %d | Department: %s",
                studentId, fullName, emailAddress, studentAge, department);
    }
}
