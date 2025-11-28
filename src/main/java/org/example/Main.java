package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Dictionary dictionary = new Dictionary();
        Hangman hangman = new Hangman();
        Game game = new Game(dictionary, hangman);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Нажмите 1 если хотите начать игру, 2 если нет");
        while (true) {
            String console = scanner.next();
            if (console.equals("1")) {
                game.startGame();
            } else if (console.equals("2")){
            break;
        }
            else {
                System.out.println("Нажмите 1 если хотите начать игру, 2 если нет");
            }
    }
    }
}