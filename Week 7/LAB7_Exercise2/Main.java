/**
 * Your Name:        Sümeyra Şanlı
 * Your Student ID:  220446023
 * Your Date:        30 November 2026
 */
public class Main {
    public static void main(String[] args) {
        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        Student[] students = {
            new Student(24444001, "Ali", 0),
            new Student(24444002, "Ayse", 0),
            new Student(24444003, "Mehmet", 0),
            new Student(24444004, "Zeynep", 0),
            new Student(24444005, "Can", 0)
        };

        for (Student student : students) {
            studentList.insertEnd(student);
            waitingQueue.enqueue(student);
        }

        waitingQueue.display();

        System.out.println("\n--- Grading Assignments ---");
        int[] grades = {80, 95, 65};
        for (int grade : grades) {
            Student student = waitingQueue.dequeue();
            studentList.updateGrade(student.studentId, grade);
            System.out.println(student.name + " graded: " + student.getGrade());
        }

        waitingQueue.display();

        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        }

        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        }

        studentList.displayForward();

        // Both algorithms start with the same unsorted record order.
        StudentDoublyList insertionList = studentList.copy();

        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();

        System.out.println("\n--- Insertion Sort Result ---");
        insertionList.insertionSort();
        insertionList.displayForward();
    }
}
