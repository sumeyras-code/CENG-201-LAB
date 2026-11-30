/**
 * BrowserDemo.java
 *
 * Your Name:        Sümeyra Şanlı
 * Your Student ID:  220446023
 * Your Date:        30 November 2026
 */
public class BrowserDemo {

    public static void main(String[] args) {
        BrowserHistory browser = new BrowserHistory();

        browser.visit("google.com");
        browser.visit("youtube.com");
        browser.goBack();
        browser.visit("Facebook.com");
        browser.goBack();
        browser.goForward();
        browser.visit("stackoverflow.com");
        browser.displayCurrentPage();
        browser.displayHistory();
    }
}

