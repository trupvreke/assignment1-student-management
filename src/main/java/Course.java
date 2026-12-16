
public class Course {

    // Private fields
    private String courseName;
    private String instructor;
    private Student[] students;

    // Constructor
    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    // Add student to array
    public void addStudent(Student s, int index) {
        if (index >= 0 && index < students.length && s != null) {
            students[index] = s;
        } else {
            System.out.println("Invalid student or index!");
        }
    }

    // Calculate average GPA
    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return sum / count;
    }

    // Find student with highest credits
    public Student highestCreditStudent() {
        Student highest = null;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (highest == null ||
                        students[i].getCredits() > highest.getCredits()) {
                    highest = students[i];
                }
            }
        }

        return highest;
    }

    // Display course information
    @Override
    public String toString() {
        int count = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                count++;
            }
        }

        return "Course: " + courseName +
                ", Instructor: " + instructor +
                ", Number of students: " + count;
    }
}
