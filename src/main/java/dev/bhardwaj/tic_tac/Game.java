package dev.bhardwaj.tic_tac;

import dev.bhardwaj.exceptions.BoardException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Game {
    private Board board;
    private Player[] players;
    private int playerToMove;
    private int winnerIndex;

    public Game() {
        this.board = new Board();
        this.players = new Player[2];
        this.playerToMove = -1;
        this.winnerIndex = -1;
    }

    public void init() {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String inputLine1 = null;
        String inputLine2 = null;
        try {
            System.out.print("Enter names of both players (comma seperated): ");
            inputLine1 = br.readLine();
            System.out.print("Enter markers(non-zero positive integers) for both players (comma seperated): ");
            inputLine2 = br.readLine();
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }

        String[] inputNames = inputLine1.split(",");
        String[] inputPlayerMarks = inputLine2.split(",");

        for (int i = 0; i < this.players.length; i++) {
            this.players[i] = new Player(inputNames[i], Integer.parseInt(inputPlayerMarks[i].trim()));
        }

        // Do toss
        System.out.println("Doing toss ...");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        this.toss();
        System.out.println(this.players[playerToMove].getName() + " has won the toss!");
        System.out.println();
    }

    public void play() {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int i = 0, j = 0; // Indices to identify a cell which the player will mark.
        do {
            this.board.print();
            // Make a player move
            System.out.print("Hi " + this.players[playerToMove].getName() + ", it's your turn. Enter the cell indices (comma seperated): ");
            String inputLine = "";

            boolean inLoop = true;
            while (inLoop) {
                try {
                    inputLine = br.readLine();
                    String[] indicesString = inputLine.split(",");
                    i = Integer.parseInt(indicesString[0].trim());
                    j = Integer.parseInt(indicesString[1].trim());
                    this.board.update(i, j, this.players[playerToMove].getChosenMark());
                    inLoop = false;
                } catch (IOException | BoardException e) {
                    System.out.println(e.getMessage());
                    System.out.println("Try again");
                }
            }

            // update the player to move
            this.updatePlayerToMove();
        } while (!this.isGameOver(i, j));

        this.board.print();

        if (this.winnerIndex != -1) {
            System.out.println("Winner: " + this.players[winnerIndex].getName());
        } else {
            System.out.println("It is a draw!");
        }

        System.out.println("The game is over!");
    }

    private boolean isGameOver(int i, int j) {
        if (this.board.getRemainingCellCount() <= 0) {
            return true;
        } else if (this.board.isWinCondition(i, j)) {
            this.winnerIndex = this.playerToMove;
            return true;
        } else {
            return false;
        }
    }

    private void toss() {
        /**
         * There are two players. They will make moves one after another.
         * So let's randomly pick the player index to start the game and after that circular increment will be done
         */

        this.playerToMove = 0;
    }

    private void updatePlayerToMove() {
        this.playerToMove = (this.playerToMove + 1) % 2;
    }
}
