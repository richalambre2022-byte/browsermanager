import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.PriorityQueue;

public class BrowserLogic {
    // 1. Doubly Linked List logic (History navigation)
    private LinkedList<String> history = new LinkedList<>();
    private int currentIndex = -1;

    // 2. Hash Table for frequency tracking (URL lookup)
    private Map<String, Integer> visitCount = new HashMap<>();

    // 3. Tree (TreeMap) for sorted Bookmark categories
    private TreeMap<String, List<String>> bookmarks = new TreeMap<>();

    // --- METHODS ---

    // Visit URL: Updates Hash Table & LinkedList
    public void visit(String url) {
        // --- ADDED VALIDATION ---
        // If the URL is empty or just the placeholder, don't visit it
        if (url == null || url.trim().isEmpty() || url.equals("URL...youtube.com")) {
            return; 
        }

        while (history.size() > currentIndex + 1) {
            history.removeLast();
        }
        history.add(url);
        currentIndex++;
        
        visitCount.put(url, visitCount.getOrDefault(url, 0) + 1);
    }

    // Back Navigation
    public String back() {
        if (currentIndex > 0) {
            currentIndex--;
            return history.get(currentIndex);
        }
        return history.isEmpty() ? "No history" : history.get(0);
    }

    // Forward Navigation
    public String forward() {
        if (currentIndex < history.size() - 1) {
            ++currentIndex;
            return history.get(currentIndex);
        }
        return history.isEmpty() ? "No history" : history.get(currentIndex);
    }

    // Bookmark Logic: Uses TreeMap to keep categories alphabetical
    public void addBookmark(String category, String url) {
        // --- ADDED VALIDATION ---
        // If either field is just the placeholder text, don't add the bookmark
        if (category.equals("Bookmark...") || url.equals("URL...youtube.com") || 
            category.trim().isEmpty() || url.trim().isEmpty()) {
            return; 
        }

        bookmarks.computeIfAbsent(category, k -> new ArrayList<>()).add(url);
    }

    // Get Bookmarks: Returns formatted text for the Pink UI
    public String getBookmarks() {
        if (bookmarks.isEmpty()) return "No bookmarks saved yet.";
        
        StringBuilder sb = new StringBuilder("--- Sorted Bookmarks (TreeMap) ---\n");
        for (Map.Entry<String, List<String>> entry : bookmarks.entrySet()) {
            sb.append("[").append(entry.getKey().toUpperCase()).append("]\n");
            for (String savedUrl : entry.getValue()) {
                sb.append("  • ").append(savedUrl).append("\n");
            }
        }
        return sb.toString();
    }

    // Top 5 Logic: Uses a Max-Heap
    public List<String> getTop5() {
        PriorityQueue<Map.Entry<String, Integer>> heap = new PriorityQueue<>(
            (a, b) -> b.getValue() - a.getValue() 
        );
        heap.addAll(visitCount.entrySet());

        List<String> results = new ArrayList<>();
        for (int i = 0; i < 5 && !heap.isEmpty(); i++) {
            Map.Entry<String, Integer> entry = heap.poll();
            results.add(entry.getKey() + " (" + entry.getValue() + " visits)");
        }
        return results;
    }
}