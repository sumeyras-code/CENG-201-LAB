/**
 * Your Name:        Sümeyra Şanlı
 * Your Student ID:  220446023
 * Your Date:        30 November 2026
 */
public class Queue {
    private Node front;
    private Node rear;

    public void enqueue(int value) {
        Node node = new Node(value);
        if (isEmpty()) {
            front = node;
        } else {
            rear.next = node;
        }
        rear = node;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty.");
        }

        int value = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return value;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        for (Node current = front; current != null; current = current.next) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }
}
