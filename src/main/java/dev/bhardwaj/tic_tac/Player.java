package dev.bhardwaj.tic_tac;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Player {
    private String name;
    private int chosenMark;
}
