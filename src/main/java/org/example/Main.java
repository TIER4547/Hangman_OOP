package org.example;

import java.util.Scanner;

import static org.example.Constant.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Dictionary dictionary = new NounsDictionary("/nounsDictionary.txt");
        Hangman hangman = new Hangman();
        Game game = new Game(dictionary, hangman);
        Scanner scanner = new Scanner(System.in);

        System.out.println(GAME_IS_STARTED);
        while (true) {
            String console = scanner.next();
            if (console.equals(START)) {
                game.startGame();
            } else if (console.equals(EXIT)){
            break;
        }
            else {
                System.out.println(GAME_IS_STARTED);
            }
    }
    }
}