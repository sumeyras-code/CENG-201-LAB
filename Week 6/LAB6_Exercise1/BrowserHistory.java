/**
 * BrowserHistory.java
 *
 * Your Name:        Sümeyra Şanlı
 * Your Student ID:  220446023
 * Your Date:        30 November 2026
 */
public class BrowserHistory {

    private final Stack backStack;
    private final Stack forwardStack;
    private String currentPage;

    public BrowserHistory() {
        backStack = new Stack();
        forwardStack = new Stack();
        currentPage = null;
    }

    public void visit(String url) {
        if (currentPage != null) {
            backStack.push(currentPage);
        }

        currentPage = url;
        clearStack(forwardStack);
        System.out.println("Visited: " + currentPage);
    }

    public void goBack() {
        if (backStack.isEmpty()) {
            System.out.println("Cannot go back!");
            return;
        }

        if (currentPage != null) {
            forwardStack.push(currentPage);
        }
        currentPage = backStack.pop();
        System.out.println("Went back to: " + currentPage);
    }

    public void goForward() {
        if (forwardStack.isEmpty()) {
            System.out.println("Cannot go forward!");
            return;
        }

        if (currentPage != null) {
            backStack.push(currentPage);
        }
        currentPage = forwardStack.pop();
        System.out.println("Went forward to: " + currentPage);
    }

    public void displayCurrentPage() {
        if (currentPage == null) {
            System.out.println("No page is open.");
        } else {
            System.out.println("Current page: " + currentPage);
        }
    }

    private void clearStack(Stack stack) {
        while (!stack.isEmpty()) {
            stack.pop();
        }
    }

    public void displayHistory() {
        System.out.println("\n========== BROWSER HISTORY ==========");
        System.out.println("Current page: " + currentPage);
        System.out.print("Back stack (top -> bottom): ");
        backStack.display();
        System.out.print("Forward stack (top -> bottom): ");
        forwardStack.display();
        System.out.println("=====================================");
    }
}

