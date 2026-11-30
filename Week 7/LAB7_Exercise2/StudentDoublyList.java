/**
 * Your Name:        Sümeyra Şanlı
 * Your Student ID:  220446023
 * Your Date:        30 November 2026
 */
public class StudentDoublyList {
    private static class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;

    public void insertEnd(Student student) {
        Node node = new Node(student);
        node.prev = tail;
        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
    }

    private Node findNode(int studentId) {
        for (Node current = head; current != null; current = current.next) {
            if (current.data.studentId == studentId) {
                return current;
            }
        }
        return null;
    }

    public Student search(int studentId) {
        Node node = findNode(studentId);
        return node == null ? null : node.data;
    }

    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);
        if (student == null) {
            return false;
        }
        student.setGrade(newGrade);
        return true;
    }

    public boolean delete(int studentId) {
        Node node = findNode(studentId);
        if (node == null) {
            return false;
        }

        if (node.prev == null) {
            head = node.next;
        } else {
            node.prev.next = node.next;
        }

        if (node.next == null) {
            tail = node.prev;
        } else {
            node.next.prev = node.prev;
        }
        return true;
    }

    public void displayForward() {
        System.out.println("\nStudent Records (Forward):");
        for (Node current = head; current != null; current = current.next) {
            System.out.println(current.data);
        }
    }

    public void displayBackward() {
        System.out.println("\nStudent Records (Backward):");
        for (Node current = tail; current != null; current = current.prev) {
            System.out.println(current.data);
        }
    }

    public void selectionSort() {
        for (Node current = head; current != null; current = current.next) {
            Node minimum = current;
            for (Node candidate = current.next; candidate != null; candidate = candidate.next) {
                if (candidate.data.getGrade() < minimum.data.getGrade()) {
                    minimum = candidate;
                }
            }
            if (minimum != current) {
                Student saved = current.data;
                current.data = minimum.data;
                minimum.data = saved;
            }
        }
    }

    public void insertionSort() {
        if (head == null) {
            return;
        }

        for (Node current = head.next; current != null; current = current.next) {
            Student student = current.data;
            Node position = current;

            while (position.prev != null && position.prev.data.getGrade() > student.getGrade()) {
                position.data = position.prev.data;
                position = position.prev;
            }
            position.data = student;
        }
    }

    StudentDoublyList copy() {
        StudentDoublyList copy = new StudentDoublyList();
        for (Node current = head; current != null; current = current.next) {
            copy.insertEnd(current.data);
        }
        return copy;
    }
}
