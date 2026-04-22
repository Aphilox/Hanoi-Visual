import javax.swing.*;
import java.awt.*;
import java.util.Stack;

/**
 * Towers of Hanoi problem using recursion to generate the moves.
 * Each peg is a stack; disks are moved recursively with animation.
 */
public class HanoiVisual extends JPanel {

    private Stack<Integer>[] pegs;   // three pegs as stacks
    private int numDisks;             // current number of disks
    private boolean solving = false;  // prevent concurrent solves

    // UI constants
    private static final int DISK_HEIGHT = 20;
    private static final int BASE_Y_OFFSET = 50;
    private static final int PEG_WIDTH = 10;
    private static final int PEG_HEIGHT = 200;
    private static final int ANIMATION_DELAY = 700; // ms

    public HanoiVisual(int numDisks) {
        this.numDisks = numDisks;
        initPegs();
    }

    /** Initialize (or reset) the pegs with disks on source (peg 0). */
    private void initPegs() {
        pegs = new Stack[3];
        for (int i = 0; i < 3; i++) {
            pegs[i] = new Stack<>();
        }
        // Push disks onto source peg (largest first, so smallest on top)
        for (int i = numDisks; i >= 1; i--) {
            pegs[0].push(i);
        }
    }

    /** Start the solving animation in a separate thread. */
    public void start() {
        if (solving) return;
        solving = true;
        new Thread(() -> {
            solve(numDisks, 0, 2, 1);   // from peg 0 to peg 2 using peg 1
            // All moves done – invoke finish on EDT
            SwingUtilities.invokeLater(this::finish);
        }).start();
    }

    /** Recursive Towers of Hanoi solver. */
    private void solve(int n, int from, int to, int aux) {
        if (n == 1) {
            moveDisk(from, to);
        } else {
            solve(n - 1, from, aux, to);
            moveDisk(from, to);
            solve(n - 1, aux, to, from);
        }
    }

    /** Move one disk from one peg to another, update display, and pause. */
    private void moveDisk(int from, int to) {
        int disk = pegs[from].pop();
        pegs[to].push(disk);

        repaint();

        try {
            Thread.sleep(ANIMATION_DELAY);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /** Called after solving finishes. Asks user whether to play again. */
    private void finish() {
        solving = false;
        int choice = JOptionPane.showConfirmDialog(this,
                "Solved! Play again?", "Towers of Hanoi",
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            askNewGame();
        } else {
            System.exit(0);
        }
    }

    /** Prompt for a new number of disks and restart. */
    private void askNewGame() {
        String input = JOptionPane.showInputDialog(this,
                "Enter number of disks (1 or more):", numDisks);
        if (input == null) {
            // User cancelled – exit
            System.exit(0);
        }
        try {
            int newNum = Integer.parseInt(input.trim());
            if (newNum < 1) throw new NumberFormatException();
            this.numDisks = newNum;
            initPegs();                 // reset pegs
            repaint();                   // show initial state
            start();                     // begin new game
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Invalid input. Please enter a positive integer.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            askNewGame(); // try again
        }
    }

    // ------------------------------------------------------------------------
    // Painting
    // ------------------------------------------------------------------------

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();

        int towerSpacing = width / 4;          // x positions of pegs
        int baseY = height - BASE_Y_OFFSET;    // y-coordinate of peg base

        // Draw the three pegs (vertical lines or thin rectangles)
        g.setColor(Color.BLACK);
        for (int i = 0; i < 3; i++) {
            int x = towerSpacing * (i + 1);
            g.fillRect(x - PEG_WIDTH / 2, baseY - PEG_HEIGHT, PEG_WIDTH, PEG_HEIGHT);
        }

        // Draw disks on each peg
        for (int peg = 0; peg < 3; peg++) {
            int xCenter = towerSpacing * (peg + 1);
            Stack<Integer> stack = pegs[peg];
            int diskCount = stack.size();

            for (int level = 0; level < diskCount; level++) {
                int diskSize = stack.get(level);           // 1 = smallest, numDisks = largest
                int diskWidth = calculateDiskWidth(diskSize);
                int y = baseY - (level + 1) * DISK_HEIGHT; // bottom to top

                // Choose a distinct color for each disk size
                g.setColor(getDiskColor(diskSize));
                g.fillRect(xCenter - diskWidth / 2, y, diskWidth, DISK_HEIGHT);

                g.setColor(Color.BLACK);
                g.drawRect(xCenter - diskWidth / 2, y, diskWidth, DISK_HEIGHT);
            }
        }
    }

    /** Scale disk width based on size, ensuring it fits between pegs. */
    private int calculateDiskWidth(int diskSize) {
        int maxWidth = (getWidth() / 4) - 20;           // towerSpacing - margin
        int minWidth = 20;
        // Linear scale: smallest disk gets minWidth, largest gets maxWidth
        return minWidth + (diskSize - 1) * (maxWidth - minWidth) / (numDisks - 1);
    }

    /** Return a color based on disk size (avoid RGB overflow). */
    private Color getDiskColor(int diskSize) {
        float hue = (diskSize - 1) * 0.8f / numDisks; // vary hue
        return Color.getHSBColor(hue, 0.8f, 0.9f);
    }

    // ------------------------------------------------------------------------
    // Main entry point
    // ------------------------------------------------------------------------

    public static void main(String[] args) {
        // Initial dialog to get number of disks
        String input = JOptionPane.showInputDialog(null,
                "Welcome to Towers of Hanoi!\nEnter number of disks (1 or more):",
                "4");
        if (input == null) {
            System.exit(0);
        }
        int numDisks;
        try {
            numDisks = Integer.parseInt(input.trim());
            if (numDisks < 1) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Invalid input. Exiting.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Create and set up the frame
        JFrame frame = new JFrame("Towers of Hanoi Visualization");
        HanoiVisual panel = new HanoiVisual(numDisks);
        frame.add(panel);
        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Start the game
        panel.start();
    }
}