package string.class_problems;

import java.util.Random;

public class RockPaperScissorsGame {

    static String[] moves = {"Rock", "Paper", "Scissors"};

    public static String generateComputerMove() {
        Random random = new Random();
        return moves[random.nextInt(3)];
    }

    public static String playRound(String playerMove, String computerMove) {
        if (playerMove.equalsIgnoreCase(computerMove)) {
            return "Draw";
        }
        if ((playerMove.equalsIgnoreCase("Rock") && computerMove.equalsIgnoreCase("Scissors")) ||
            (playerMove.equalsIgnoreCase("Paper") && computerMove.equalsIgnoreCase("Rock")) ||
            (playerMove.equalsIgnoreCase("Scissors") && computerMove.equalsIgnoreCase("Paper"))) {
            return "Player Wins";
        }
        return "Computer Wins";
    }

    public static void main(String[] args) {
        int totalRounds = 5;
        String[] playerMoves = {"Rock", "Paper", "Scissors", "Rock", "Paper"};
        String[] roundResults = new String[totalRounds];
        String[] computerMoves = new String[totalRounds];

        int wins = 0, losses = 0, draws = 0;

        System.out.println("Round | Player Move | Computer Move | Result");
        for (int i = 0; i < totalRounds; i++) {
            computerMoves[i] = generateComputerMove();
            roundResults[i] = playRound(playerMoves[i], computerMoves[i]);

            System.out.println((i + 1) + " | " + playerMoves[i] + " | " + computerMoves[i] + " | " + roundResults[i]);

            if (roundResults[i].equals("Player Wins")) wins++;
            else if (roundResults[i].equals("Computer Wins")) losses++;
            else draws++;
        }

        double winPercentage = (wins * 100.0) / totalRounds;
        System.out.println("\nFinal Summary:");
        System.out.println("Wins: " + wins + " | Losses: " + losses + " | Draws: " + draws + " | Win % = " + winPercentage + "%");
    }
}
