/**
 * PalindromeDemo.java
 *
 * Your Name:        Sümeyra Şanlı
 * Your Student ID:  220446023
 * Your Date:        30 November 2026
 */
import java.util.Scanner;

public class PalindromeDemo {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = input.nextLine();

        Stack stack = new Stack(text.length());
        Queue queue = new Queue(text.length());

        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            stack.push(character);
            queue.enqueue(character);
        }

        boolean isPalindrome = true;
        while (!queue.isEmpty()) {
            char stackCharacter = stack.pop();
            char queueCharacter = queue.dequeue();

            if (stackCharacter != queueCharacter) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("\"" + text + "\" is a palindrome.");
        } else {
            System.out.println("\"" + text + "\" is not a palindrome.");
        }

        input.close();
    }
}

