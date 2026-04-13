import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        BrowserLogic browser = new BrowserLogic();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n--- BROWSER MANAGER MENU ---");
            System.out.println("1. Visit URL | 2. Back | 3. Forward | 4. Bookmark | 5. Top 5 | 6. View Bookmarks | 7. Exit");
            System.out.print("Choice: ");
            
            if (!scanner.hasNextInt()) {
                scanner.next(); 
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            if (choice == 1) {
                System.out.print("Enter URL: ");
                browser.visit(scanner.nextLine());
            } else if (choice == 2) {
                System.out.println("Back to: " + browser.back());
            } else if (choice == 3) {
                System.out.println("Forward to: " + browser.forward());
            } else if (choice == 4) {
                System.out.print("Category: ");
                String cat = scanner.nextLine();
                System.out.print("URL: ");
                String url = scanner.nextLine();
                browser.addBookmark(cat, url);
            } else if (choice == 5) {
                List<String> top = browser.getTop5();
                System.out.println("--- Top 5 Visited ---");
                for (String s : top) {
                    System.out.println(s); // Fixed: changed 'site' to 's'
                }
            } else if (choice == 6) {
                System.out.println(browser.getBookmarks());
            } else if (choice == 7) {
                System.out.println("Exiting...");
                break;
            }
        }
        scanner.close();
    }
}