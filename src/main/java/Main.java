
public class Main {

    // Find student with the highest GPA
    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        Student top = null;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null ||
                        arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }

        return top;
    }

    // Count honors students
    public static int countHonors(Student[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }

        return count;
    }

    // Calculate total credits
    public static int totalCredits(Student[] arr) {
        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }

        return total;
    }

    // Main method
    public static void main(String[] args) {

        // Create students
        Student[] students = new Student[5];

        students[0] = new Student("Alex", "S001", "IT");
        students[1] = new Student("Anna", "S002", "CS");
        students[2] = new Student("John", "S003", "Big Data");
        students[3] = new Student("Maria", "S004", "Software Engineering");
        students[4] = new Student("David", "S005", "Cybersecurity");

        // Update GPA and credits
        students[0].updateGPA(3.8);
        students[1].updateGPA(3.2);
        students[2].updateGPA(3.6);
        students[3].updateGPA(3.9);
        students[4].updateGPA(2.9);

        students[0].addCredits(30);
        students[1].addCredits(45);
        students[2].addCredits(25);
        students[3].addCredits(35);
        students[4].addCredits(20);

        // Print all students
        System.out.println("===== STUDENT INFORMATION =====");

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        // Create a course
        Course programming =
                new Course("Programming", "Mr. Smith", 5);

        // Add students to course
        for (int i = 0; i < students.length; i++) {
            programming.addStudent(students[i], i);
        }

        // Course information
        System.out.println("\n===== COURSE INFORMATION =====");
        System.out.println(programming);

        System.out.printf("Average GPA: %.2f%n",
                programming.courseAverageGPA());

        Student highestCredit = programming.highestCreditStudent();

        System.out.println("Highest credit student: " + highestCredit);

        // Array processing tasks
        System.out.println("\n===== ARRAY PROCESSING =====");

        Student topStudent = getTopStudent(students);

        System.out.println("Top GPA student: " + topStudent);
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }
}
