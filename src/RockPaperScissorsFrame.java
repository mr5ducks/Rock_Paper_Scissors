import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
public class RockPaperScissorsFrame extends JFrame {
private int playerWins = 0;
private int computerWins = 0;
private int ties = 0;
private int rockCount = 0;
private int paperCount = 0;
private int scissorsCount = 0;
private String lastPlayerMove = null;
private JTextField txtPlayerWins;
private JTextField txtComputerWins;
private JTextField txtTies;
private JTextArea txtResults;
private Strategy cheat = new Cheat();
private Strategy randomStrategy = new RandomStrategy();
private Strategy leastUsed = new LeastUsed();
private Strategy mostUsed = new MostUsed();
private Strategy lastUsed = new LastUsed();
private Random rand = new Random();
public RockPaperScissorsFrame() {
        setTitle("Rock Paper Scissors Game");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        buildGUI();
        setVisible(true);
}
private void buildGUI() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Make a move"));
        JButton btnRock = new JButton("Rock");
        JButton btnPaper = new JButton("Paper");
        JButton btnScissors = new JButton("Scissors");
        JButton btnQuit = new JButton("Quit");
        buttonPanel.add(btnRock);
        buttonPanel.add(btnPaper);
        buttonPanel.add(btnScissors);
        buttonPanel.add(btnQuit);
        add(buttonPanel, BorderLayout.NORTH);
        JPanel statsPanel = new JPanel(new GridLayout(3, 2));
        statsPanel.add(new JLabel("Player Wins"));
        txtPlayerWins = new JTextField("0");
        txtPlayerWins.setEditable(false);
        statsPanel.add(txtPlayerWins);
        statsPanel.add(new JLabel("Robot Wins"));
        txtComputerWins = new JTextField("0");
        txtComputerWins.setEditable(false);
        statsPanel.add(txtComputerWins);
        statsPanel.add(new JLabel("Ties"));
        txtTies = new JTextField("0");
        txtTies.setEditable(false);
        statsPanel.add(txtTies);
        add(statsPanel, BorderLayout.WEST);
        txtResults = new JTextArea();
        txtResults.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtResults);
        add(scrollPane, BorderLayout.CENTER);
        ActionListener listener = e -> {
        String move = "";
        if (e.getSource() == btnRock) move = "R";
        if (e.getSource() == btnPaper) move = "P";
        if (e.getSource() == btnScissors) move = "S";
        if (e.getSource() == btnQuit) System.exit(0);
        if (!move.equals(""))
                playGame(move);
        };
        btnRock.addActionListener(listener);
        btnPaper.addActionListener(listener);
        btnScissors.addActionListener(listener);
        btnQuit.addActionListener(listener);
    }
    private void playGame(String playerMove) {
        updatePlayerCounts(playerMove);
        int probability = rand.nextInt(100) + 1;
        Strategy chosenStrategy;
        String strategyName;
        if (probability <= 10) {
        chosenStrategy = cheat;
        strategyName = "Cheat";
        } else if (probability <= 30) {
        chosenStrategy = leastUsed;
        strategyName = "Least Used";
        } else if (probability <= 50) {
        chosenStrategy = mostUsed;
        strategyName = "Most Used";
        } else if (probability <= 70) {
        chosenStrategy = lastUsed;
        strategyName = "Last Used";
        } else {
        chosenStrategy = randomStrategy;
        strategyName = "Random";
        }
        String computerMove = chosenStrategy.getMove(playerMove);
        determineWinner(playerMove, computerMove, strategyName);
        lastPlayerMove = playerMove;
    }
    private void determineWinner(String player, String computer, String strategy) {
        String result;
        if (player.equals(computer)) {
        ties++;
        result = "Tie game";
        }
        else if ((player.equals("R") && computer.equals("S")) ||
                (player.equals("P") && computer.equals("R")) ||
                (player.equals("S") && computer.equals("P"))) {
            playerWins++;
            result = "Player wins";
        }
        else {
        computerWins++;
        result = "Robot wins";
        }
        txtPlayerWins.setText(String.valueOf(playerWins));
        txtComputerWins.setText(String.valueOf(computerWins));
        txtTies.setText(String.valueOf(ties));
        txtResults.append(
                "Player " + player +
                        " Robot " + computer +
                        " → " + result +
                        " Strategy " + strategy + ")\n"
        );
    }
    private void updatePlayerCounts(String move) {
        switch (move) {
            case "R": rockCount++; break;
            case "P": paperCount++; break;
            case "S": scissorsCount++; break;
        }
    }
    private class LeastUsed implements Strategy {
        public String getMove(String playerMove) {
            int min = Math.min(rockCount, Math.min(paperCount, scissorsCount));
            if (min == rockCount) return "P";
            if (min == paperCount) return "S";
            return "R";
        }
    }
    private class MostUsed implements Strategy {
        public String getMove(String playerMove) {
            int max = Math.max(rockCount, Math.max(paperCount, scissorsCount));
            if (max == rockCount) return "P";
            if (max == paperCount) return "S";
            return "R";
        }
    }
    private class LastUsed implements Strategy {
        public String getMove(String playerMove) {
            if (lastPlayerMove == null)
            return randomStrategy.getMove(playerMove);
            switch (lastPlayerMove) {
                case "R": return "P";
                case "P": return "S";
                case "S": return "R";
                default: return "R";
            }
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new RockPaperScissorsFrame()
        );
    }
}