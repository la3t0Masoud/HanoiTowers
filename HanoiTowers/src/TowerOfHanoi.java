import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class TowerOfHanoi extends JPanel {

    private Stack<Integer>[] towers = new Stack[3];
    private int numDisks;
    private static final int DISK_WIDTH = 30;
    private static final int DISK_HEIGHT = 10;
    private static final int TOWER_WIDTH = 10;
    private static final int TOWER_HEIGHT = 200;
    private Map<Integer, Color> diskColors = new HashMap<>();

    public TowerOfHanoi(int numDisks) {
        this.numDisks = numDisks;
        for (int i = 0; i < 3; i++) {
            towers[i] = new Stack<>();
        }
        for (int i = numDisks; i > 0; i--) {
            towers[0].push(i);
            diskColors.put(i, new Color((int) (Math.random() * 0x1000000)));
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < 3; i++) {
            int x = (i + 1) * getWidth() / 4;
            int y = getHeight();
            g.fillRect(x - TOWER_WIDTH / 2, y, TOWER_WIDTH, -TOWER_HEIGHT);
            Stack<Integer> tower = towers[i];
            for (int j = 0; j < tower.size(); j++) {
                int diskWidth = tower.get(j) * DISK_WIDTH;
                g.setColor(diskColors.get(tower.get(j)));
                g.fillRect(x - diskWidth / 2, y - (j + 1) * DISK_HEIGHT, diskWidth, DISK_HEIGHT);
            }
        }
    }

    public void solve() {
        moveDisks(numDisks, 0, 2, 1);
    }

    private void moveDisks(int n, int from, int to, int via) {
        if (n > 0) {
            moveDisks(n - 1, from, via, to);
            int disk = towers[from].pop();
            towers[to].push(disk);
            repaint();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            moveDisks(n - 1, via, to, from);
        }
    }

    public static void main(String[] args) {
        int numDisks = Integer.parseInt(JOptionPane.showInputDialog("Enter the number of disks:"));
        TowerOfHanoi panel = new TowerOfHanoi(numDisks);
        JFrame frame = new JFrame("Tower of Hanoi");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.setSize(600, 400);
        frame.setVisible(true);
        panel.solve();
    }
}