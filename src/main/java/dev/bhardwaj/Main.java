package dev.bhardwaj;

import dev.bhardwaj.tic_tac.Game;

public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        game.init();
        game.play();
    }
}