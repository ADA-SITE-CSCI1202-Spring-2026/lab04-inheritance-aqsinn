class Person {

    private String firstName;
    private String lastName;
    private String gender;

    public Person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String toString() {
        return firstName + " " + lastName + ", " + gender;
    }

    public boolean equals(Person p) {
        return firstName.equals(p.firstName) &&
                lastName.equals(p.lastName) &&
                gender.equals(p.gender);
    }
}


 class Teacher extends Person {

    private String department;
    private String courses;

    public Teacher(String firstName, String lastName, String gender,
                   String department, String courses) {
        super(firstName, lastName, gender);
        this.department = department;
        this.courses = courses;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getCourses() { return courses; }
    public void setCourses(String courses) { this.courses = courses; }

    public String toString() {
        return super.toString() +
                ", Depart: " + department +
                ", Courses: " + courses;
    }

    public boolean equals(Teacher t) {
        return super.equals(t) &&
                department.equals(t.department) &&
                courses.equals(t.courses);
    }
}


 class Student extends Person {

    private String studentId;

    public Student(String firstName, String lastName, String gender,
                   String studentId) {
        super(firstName, lastName, gender);
        this.studentId = studentId;
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String toString() {
        return super.toString() +
                ", ID: " + studentId;
    }

    public boolean equals(Student s) {
        return super.equals(s) &&
                studentId.equals(s.studentId);
    }
}

 class PhdStudent extends Student {

    private String department;
    private String courses;

    public PhdStudent(String firstName, String lastName, String gender,
                      String studentId, String department, String courses) {
        super(firstName, lastName, gender, studentId);
        this.department = department;
        this.courses = courses;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getCourses() { return courses; }
    public void setCourses(String courses) { this.courses = courses; }

    public String toString() {
        return super.toString() +
                ", Dept: " + department +
                ", Courses: " + courses;
    }

    public boolean equals(PhdStudent p) {
        return super.equals(p) &&
                department.equals(p.department) &&
                courses.equals(p.courses);
    }
}

public class Exercise8 {

    public static void main(String[] args) {

        Person p = new Person("Aki", "nem", "M");
        Teacher t = new Teacher("Yui", "Kai", "F",
                "Magic", "Spells");
        Student s = new Student("Rin", "nOra", "F",
                "S01");
        PhdStudent ps = new PhdStudent("Haku", "Zen", "M",
                "P99", "Ninja", "Shadow Arts");

        System.out.println(p);
        System.out.println(t);
        System.out.println(s);
        System.out.println(ps);

        System.out.println(t.equals(t));
        System.out.println(ps.equals(ps));
    }
}