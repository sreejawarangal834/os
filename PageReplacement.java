import java.util.*;

public class PageReplacement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input reference string
        System.out.print("Enter number of pages in reference string: ");
        int n = sc.nextInt();
        int[] pages = new int[n];

        System.out.println("Enter the reference string:");
        for (int i = 0; i < n; i++) {
            pages[i] = sc.nextInt();
        }

        // Input number of frames
        System.out.print("Enter number of frames: ");
        int frames = sc.nextInt();

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. FIFO");
            System.out.println("2. LRU");
            System.out.println("3. Optimal");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: fifo(pages, frames); break;
                case 2: lru(pages, frames); break;
                case 3: optimal(pages, frames); break;
                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // ================= FIFO =================
    static void fifo(int[] pages, int frames) {
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> set = new HashSet<>();
        int faults = 0;
        int step = 1;

        System.out.println("\nFIFO Simulation:");
        System.out.println("Step\tPage\tFrames\t\tStatus");

        for (int page : pages) {
            String status;

            if (!set.contains(page)) {
                if (queue.size() == frames) {
                    int removed = queue.poll();
                    set.remove(removed);
                }
                queue.add(page);
                set.add(page);
                faults++;
                status = "MISS";
            } else {
                status = "HIT";
            }

            System.out.println(step++ + "\t" + page + "\t" + queue + "\t" + status);
        }

        System.out.println("Total Page Faults (FIFO): " + faults);
    }

    // ================= LRU =================
    static void lru(int[] pages, int frames) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        Map<Integer, Integer> recent = new HashMap<>();
        int faults = 0;
        int step = 1;

        System.out.println("\nLRU Simulation:");
        System.out.println("Step\tPage\tFrames\t\tStatus");

        for (int i = 0; i < pages.length; i++) {
            int page = pages[i];
            String status;

            if (!set.contains(page)) {
                if (set.size() == frames) {
                    int lruIndex = Integer.MAX_VALUE;
                    int lruPage = -1;

                    for (int p : set) {
                        if (recent.get(p) < lruIndex) {
                            lruIndex = recent.get(p);
                            lruPage = p;
                        }
                    }
                    set.remove(lruPage);
                }
                set.add(page);
                faults++;
                status = "MISS";
            } else {
                status = "HIT";
            }

            recent.put(page, i);

            System.out.println(step++ + "\t" + page + "\t" + set + "\t" + status);
        }

        System.out.println("Total Page Faults (LRU): " + faults);
    }

    // ================= OPTIMAL =================
    static void optimal(int[] pages, int frames) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        int faults = 0;
        int step = 1;

        System.out.println("\nOptimal Simulation:");
        System.out.println("Step\tPage\tFrames\t\tStatus");

        for (int i = 0; i < pages.length; i++) {
            int page = pages[i];
            String status;

            if (!set.contains(page)) {
                if (set.size() == frames) {
                    int farthest = -1;
                    int pageToRemove = -1;

                    for (int p : set) {
                        int j;
                        for (j = i + 1; j < pages.length; j++) {
                            if (pages[j] == p) break;
                        }

                        if (j == pages.length) {
                            pageToRemove = p;
                            break;
                        } else if (j > farthest) {
                            farthest = j;
                            pageToRemove = p;
                        }
                    }
                    set.remove(pageToRemove);
                }

                set.add(page);
                faults++;
                status = "MISS";
            } else {
                status = "HIT";
            }

            System.out.println(step++ + "\t" + page + "\t" + set + "\t" + status);
        }

        System.out.println("Total Page Faults (Optimal): " + faults);
    }
}