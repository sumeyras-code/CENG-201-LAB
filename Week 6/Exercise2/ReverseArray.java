/**
 * ReverseArray.java
 *
 * Your Name:        Sümeyra Şanlı
 * Your Student ID:  220446023
 * Your Date:        30 November 2026
 */
public class ReverseArray {

    public static void reverseArray(int[] array, int left, int right) {
        if (left >= right) {
            return;
        }

        int temporary = array[left];
        array[left] = array[right];
        array[right] = temporary;

        reverseArray(array, left + 1, right - 1);
    }

    public static void displayArray(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original array:");
        displayArray(numbers);

        reverseArray(numbers, 0, numbers.length - 1);

        System.out.println("\nReversed array:");
        displayArray(numbers);
    }
}

