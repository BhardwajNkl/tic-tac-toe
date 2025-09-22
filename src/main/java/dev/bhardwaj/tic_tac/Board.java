package dev.bhardwaj.tic_tac;

import dev.bhardwaj.exceptions.BoardException;
import lombok.Getter;

public class Board {
    private int[][] boardMatrix;
    @Getter
    private int remainingCellCount;

    public Board() {
        this.boardMatrix = new int[3][3];
        this.remainingCellCount = 9;
    }

    public void print() {
        for (int i = 0; i < this.boardMatrix.length; i++) {
            for (int j = 0; j < this.boardMatrix[i].length; j++) {
                System.out.print(this.boardMatrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public void update(int i, int j, int mark) throws BoardException {
        if (i >= this.boardMatrix.length || j >= this.boardMatrix[i].length || this.boardMatrix[i][j] != 0) {
            throw new BoardException("Cannot update! This cell is either already marked or cell address is wrong!");
        }
        this.boardMatrix[i][j] = mark;
        this.remainingCellCount--;
    }

    public boolean isWinCondition(int i, int j) {
        // Checking for a given cell [i,j]. This is the latest marked cell.

        // condition-1: the row has all same values.

        // Condition-2: The column has all same values.

        // Condition 3: If [i.j] is on diagonal then check diagonal(s).

        return false;
    }
}
