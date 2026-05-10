import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class SmarterLastManStanding extends JFrame {

    private JCheckBox[] boxes = new JCheckBox[10];
    private JButton endTurn = new JButton("End Turn");
    private JButton reset = new JButton("Reset Game");
    private JLabel scoreLabel = new JLabel("Player: 0 | Computer: 0");

    private int playerWins = 0;
    private int computerWins = 0;

    private Random rand = new Random();

    private static final Color PLAYER_COLOR = new Color(182, 244, 246);
    private static final Color COMPUTER_COLOR = new Color(248, 196, 196);
    private static final Color DEFAULT_COLOR = Color.WHITE;

    public SmarterLastManStanding() {
        super("Smarter Last Man Standing");

        setLayout(new BorderLayout());

        JPanel boxPanel = new JPanel(new GridLayout(2, 5));

        for (int i = 0; i < 10; i++) {
            boxes[i] = new JCheckBox("Box " + (i + 1));
            boxes[i].setOpaque(true);
            boxes[i].setBackground(DEFAULT_COLOR);
            boxPanel.add(boxes[i]);
        }

        JPanel bottom = new JPanel(new GridLayout(3, 1));
        bottom.add(endTurn);
        bottom.add(reset);
        bottom.add(scoreLabel);

        add(boxPanel, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        endTurn.addActionListener(e -> playerTurn());
        reset.addActionListener(e -> resetGame());

        setSize(400, 320);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void playerTurn() {
        ArrayList<JCheckBox> picked = new ArrayList<>();

        for (JCheckBox b : boxes) {
            if (b.isSelected() && b.isEnabled()) {
                picked.add(b);
            }
        }

        if (picked.size() < 1 || picked.size() > 3) {
            JOptionPane.showMessageDialog(this, "Pick 1 to 3 boxes");
            return;
        }

        for (JCheckBox b : picked) {
            b.setEnabled(false);
            b.setSelected(false);
            b.setBackground(PLAYER_COLOR);
        }

        if (checkWin("Player")) return;

        computerTurn();
    }

    private void computerTurn() {
        ArrayList<JCheckBox> available = getAvailableBoxes();
        int remaining = available.size();

        int take = bestMove(remaining);

        for (int i = 0; i < take && available.size() > 0; i++) {
            int index = rand.nextInt(available.size());
            JCheckBox chosen = available.remove(index);

            chosen.setEnabled(false);
            chosen.setSelected(false);
            chosen.setBackground(COMPUTER_COLOR);
        }

        checkWin("Computer");
    }

    private int bestMove(int remaining) {
        for (int i = 1; i <= 3; i++) {
            if (remaining - i >= 0 && (remaining - i) % 4 == 0) {
                return i;
            }
        }
        return Math.min(3, rand.nextInt(3) + 1);
    }

    private ArrayList<JCheckBox> getAvailableBoxes() {
        ArrayList<JCheckBox> list = new ArrayList<>();
        for (JCheckBox b : boxes) {
            if (b.isEnabled()) list.add(b);
        }
        return list;
    }

    private boolean checkWin(String player) {
        for (JCheckBox b : boxes) {
            if (b.isEnabled()) return false;
        }

        if (player.equals("Player")) playerWins++;
        else computerWins++;

        scoreLabel.setText("Player: " + playerWins + " | Computer: " + computerWins);

        JOptionPane.showMessageDialog(this, player + " wins!");

        endTurn.setEnabled(false);
        return true;
    }

    private void resetGame() {
        for (JCheckBox b : boxes) {
            b.setEnabled(true);
            b.setSelected(false);
            b.setBackground(DEFAULT_COLOR);
        }

        endTurn.setEnabled(true);
    }

    public static void main(String[] args) {
        new SmarterLastManStanding();
    }
}