/**
 * Stack.java
 *
 * Your Name:        Sümeyra Şanlı
 * Your Student ID:  220446023
 * Your Date:        30 November 2026
 */
public class Stack {

    private final char[] items;
    private int top;

    public Stack(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative.");
        }
        items = new char[capacity];
        top = -1;
    }

    public void push(char value) {
        if (isFull()) {
            throw new IllegalStateException("Stack is full.");
        }
        items[++top] = value;
    }

    public char pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }
        return items[top--];
    }

    public char peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }
        return items[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == items.length - 1;
    }
}

