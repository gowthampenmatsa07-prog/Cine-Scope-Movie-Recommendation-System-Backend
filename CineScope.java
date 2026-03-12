import java.util.*;

/**
 * =============================================================================
 * CO1: Algorithmic Efficiency & Classical Sorting (Bubble Sort O(n^2))
 * CO2: Abstract Data Types (Singly Linked List for Watch History)
 * CO3: Stacks & Queues (Search History & Watchlist)
 * CO4: Hash-Based structures (HashMap for O(1) Lookup)
 * CO5/CO6: Practical Application Development (Real-world movie dataset)
 * =============================================================================
 */

class Movie {
    String title;
    double rating;
    String director;

    Movie(String title, double rating, String director) {
        this.title = title;
        this.rating = rating;
        this.director = director;
    }

    @Override
    public String toString() {
        return String.format("⭐ %-3.1f | %-25s | Dir: %s", rating, title, director);
    }
}

// CO2: Linked List Node for History
class HistoryNode {
    String data;
    HistoryNode next;
    HistoryNode(String d) { this.data = d; this.next = null; }
}

public class CineScope {
    // CO4: HashMap for Fast Search
    private static Map<String, Movie> movieMap = new HashMap<>();
    // CO3: Stack and Queue
    private static Stack<String> recentSearches = new Stack<>();
    private static Queue<String> watchList = new LinkedList<>();
    // CO2: Linked List Head
    private static HistoryNode historyHead = null;

    public static void main(String[] args) {
        seedFullDatabase(); // Loads all 20 movies
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- 🎬 CINESCOPE: FULL DATASET ENGINE ---");
            System.out.println("1. SEARCH Movie (O(1) HashMap)");
            System.out.println("2. RANK All Movies (O(n^2) Bubble Sort)");
            System.out.println("3. ADD to Watchlist (FIFO Queue)");
            System.out.println("4. VIEW Recent Searches (LIFO Stack)");
            System.out.println("5. VIEW Full History (Linked List)");
            System.out.println("6. EXIT");
            System.out.print("Action: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter Movie Title: ");
                    String input = sc.nextLine();
                    processSearch(input);
                    break;
                case "2":
                    displaySorted();
                    break;
                case "3":
                    System.out.print("Movie to Watchlist: ");
                    watchList.add(sc.nextLine());
                    System.out.println("Queue Updated: " + watchList);
                    break;
                case "4":
                    System.out.println("Stack (Latest First): " + recentSearches);
                    break;
                case "5":
                    displayHistory();
                    break;
                case "6":
                    System.out.println("Goodbye! 🍿");
                    sc.close(); // Good practice to close scanner
                    return;
                default:
                    System.out.println("Invalid Option.");
            }
        }
    }

    private static void processSearch(String title) {
        // CO3: Stack Push
        recentSearches.push(title);
        
        // CO2: Linked List Add (Append to end)
        HistoryNode newNode = new HistoryNode(title);
        if (historyHead == null) {
            historyHead = newNode;
        } else {
            HistoryNode temp = historyHead;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }

        // CO4: HashMap Lookup
        Movie m = movieMap.get(title.toLowerCase());
        if (m != null) {
            System.out.println("✅ FOUND: " + m);
        } else {
            System.out.println("❌ Movie not found in database.");
        }
    }

    private static void displaySorted() {
        // CO1: Bubble Sort Logic
        List<Movie> list = new ArrayList<>(movieMap.values());
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Sorting descending by rating
                if (list.get(j).rating < list.get(j + 1).rating) {
                    Movie temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
        System.out.println("\n--- RANKED MOVIES (TOP TO BOTTOM) ---");
        for (Movie m : list) System.out.println(m);
    }

    private static void displayHistory() {
        HistoryNode temp = historyHead;
        System.out.print("HISTORY: ");
        if (temp == null) System.out.print("Empty");
        while (temp != null) {
            System.out.print("[" + temp.data + "] -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    private static void seedFullDatabase() {
        addMovie("Inception", 8.8, "Christopher Nolan");
        addMovie("Interstellar", 8.6, "Christopher Nolan");
        addMovie("The Dark Knight", 9.0, "Christopher Nolan");
        addMovie("Avatar", 7.8, "James Cameron");
        addMovie("Titanic", 7.9, "James Cameron");
        addMovie("Joker", 8.4, "Todd Phillips");
        addMovie("Gladiator", 8.5, "Ridley Scott");
        addMovie("John Wick", 7.4, "Chad Stahelski");
        addMovie("Avengers Endgame", 8.4, "Russo Brothers");
        addMovie("RRR", 8.0, "S.S. Rajamouli");
        addMovie("Baahubali 2", 8.2, "S.S. Rajamouli");
        addMovie("Pushpa", 7.6, "Sukumar");
        addMovie("3 Idiots", 8.4, "Rajkumar Hirani");
        addMovie("Dangal", 8.4, "Nitesh Tiwari");
        addMovie("Parasite", 8.5, "Bong Joon-ho");
        addMovie("Spider-Man No Way Home", 8.3, "Jon Watts");
        addMovie("Doctor Strange", 7.5, "Scott Derrickson");
        addMovie("Black Panther", 7.3, "Ryan Coogler");
        addMovie("KGF Chapter 2", 8.4, "Prashanth Neel");
        addMovie("KGF Chapter 1", 8.2, "Prashanth Neel");
    }

    private static void addMovie(String t, double r, String d) {
        movieMap.put(t.toLowerCase(), new Movie(t, r, d));
    }
}