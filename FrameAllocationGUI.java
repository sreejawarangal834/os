import java.awt.*;
import java.util.*;
import javax.swing.*;

public class FrameAllocationGUI {

    static int totalFrames;
    static int numProcesses;
    static int[] processSizes;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total available frames: ");
        totalFrames = sc.nextInt();

        System.out.print("Enter number of processes: ");
        numProcesses = sc.nextInt();

        processSizes = new int[numProcesses];
        System.out.println("Enter sizes of processes:");
        for (int i = 0; i < numProcesses; i++) {
            System.out.print("P" + (i + 1) + ": ");
            processSizes[i] = sc.nextInt();
        }

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Minimum Allocation");
            System.out.println("2. Equal Allocation");
            System.out.println("3. Proportional Allocation");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            int[] allocation = new int[numProcesses];

            switch (choice) {

                // ===== MINIMUM =====
                case 1:
                    int min = 3;
                    if (min * numProcesses > totalFrames) {
                        System.out.println("Not enough frames!");
                        continue;
                    }
                    for (int i = 0; i < numProcesses; i++) {
                        allocation[i] = min;
                    }
                    break;

                // ===== EQUAL =====
                case 2:
                    int equal = totalFrames / numProcesses;
                    int remaining = totalFrames % numProcesses;

                    for (int i = 0; i < numProcesses; i++) {
                        allocation[i] = equal;
                    }

                    for (int i = 0; i < remaining; i++) {
                        allocation[i]++;
                    }
                    break;

                // ===== PROPORTIONAL =====
                case 3:
                    int sum = Arrays.stream(processSizes).sum();
                    int allocated = 0;

                    for (int i = 0; i < numProcesses; i++) {
                        allocation[i] =
                                (processSizes[i] * totalFrames) / sum;
                        allocated += allocation[i];
                    }

                    int leftover = totalFrames - allocated;

                    for (int i = 0; i < leftover; i++) {
                        allocation[i]++;
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
                    continue;
            }

            // Console Output
            System.out.println("\nProcess\tSize\tFrames");
            for (int i = 0; i < numProcesses; i++) {
                System.out.println("P" + (i + 1) + "\t" +
                        processSizes[i] + "\t" +
                        allocation[i]);
            }

            showSimpleGUI(allocation);
        }
    }

    // ===== SIMPLE GUI =====
    static void showSimpleGUI(int[] allocation) {

        JFrame frame = new JFrame("Frame Allocation");
        frame.setSize(800, 250);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                int x = 50;
                int y = 80;
                int height = 40;
 
                int scale = 600 / totalFrames;

                g.setColor(Color.BLACK);

                for (int i = 0; i < numProcesses; i++) {

                int width = allocation[i] * scale;

                    // Draw box
                    g.drawRect(x, y, width, height);

                    // Label inside
                    g.drawString("P" + (i + 1) +
                            " (" + allocation[i] + ")",
                            x + 5, y + 25);

                    x += width;
                }
            }
        };

        frame.add(panel);
        frame.setVisible(true);
    }
}