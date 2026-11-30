/**
 * Your Name:        Sümeyra Şanlı
 * Your Student ID:  220446023
 * Your Date:        30 November 2026
 */
public class StudentQueue {
    private static class Node {
        final Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    private Node front;
    private Node rear;

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(Student student) {
        Node node = new Node(student);
        if (isEmpty()) {
            front = node;
        } else {
            rear.next = node;
        }
        rear = node;
    }

    public Student dequeue() {
        if (isEmpty()) {
            return null;
        }

        Student student = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return student;
    }

    public void display() {
        System.out.println("\nWaiting Queue:");
        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        for (Node current = front; current != null; current = current.next) {
            System.out.println(current.data);
        }
    }
}
