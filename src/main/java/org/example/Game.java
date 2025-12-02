package org.example;

import java.util.*;

public class Game {
    private final Dictionary dictionary;
    private final Hangman hangman;
    private final Set<String> usedCharacters = new HashSet<>();

    private char[] maskCharacters;
    private boolean gameNotFinished = true;
    private int triesLeft = 6;
    private int pictureNumber = 0;
    private Scanner scanner = new Scanner(System.in);

    public Game(Dictionary dictionary, Hangman hangman) {
        this.dictionary = dictionary;
        this.hangman = hangman;
    }

    public void startGame() {
        System.out.println("""
                Игра началась!
                Вам нужно угадать загаданное слово по буквам!
                Количество попыток ограничено!
                """);
        String word = dictionary.getRandomWord();
        maskWord(word);
        System.out.println(maskCharacters);
        openCharacters(word);
    }

    public void maskWord(String word) {
        List<String> words = new ArrayList<>();
        maskCharacters = new char[word.length()];
        for (int i = 0; i < word.length(); i++) {
            maskCharacters[i] = '*';
        }
    }

    private void openCharacters(String word) {
        char[] character = word.toCharArray();
        while (gameNotFinished) {
            String guessCharacter = scanner.next().toLowerCase();;
            while (gameNotFinished){
                if (guessCharacter.matches("[А-Яа-яЁё]+")){
                    break;
                }
                    System.out.println("Введите только русские буквы!");
                    guessCharacter =  scanner.next().toLowerCase();

            }
            if (guessCharacter.length() > 1) {
                System.out.println("Ошибка! Введите только 1 букву");
                continue;
            }

            checkIfWordContainsCharacter(word, character, guessCharacter);

            System.out.println("Использованные буквы: " + usedCharacters);
            System.out.println(maskCharacters);

            if (Arrays.equals(maskCharacters, character)) {
                System.out.println("Поздравляем! Вы выиграли! угаданное слово: " + word);
                gameNotFinished = false;
            }
        }
    }

    private void guessedWrongCharacter(String word, String guessedCharacter) {
        if (usedCharacters.contains(guessedCharacter)){
            System.out.println("Вы уже вводили данную букву. Попробуйте ввести другую");
        }
        else {
            triesLeft--;
            hangman.print(pictureNumber++);
            System.out.println("Ошибка! Такой буквы в слове нет");
            System.out.println("Осталось количество попыток: " + triesLeft);
            usedCharacters.add(guessedCharacter);
            if (triesLeft == 0) {
                System.out.println("Вы проиграли!");
                System.out.println("Слово которое было загадано: " + word);
                gameNotFinished = false;
            }
        }

    }

    private void checkForUsedCharacters(String guessedCharacter) {
        if (usedCharacters.contains(guessedCharacter)) {
            System.out.println("Вы уже вводили данную букву. Попробуйте ввести другую");
        }
                else {
                usedCharacters.add(guessedCharacter);
                }
        }

    private void checkIfWordContainsCharacter(String word, char[] character ,String guessedCharacter){
        if (word.contains(guessedCharacter)) {
            checkForUsedCharacters(guessedCharacter);
            for (int i = 0; i < word.length(); i++) {
                if (character[i] == guessedCharacter.charAt(0)) {
                    maskCharacters[i] = character[i];
                }
            }
        }
        else {
            guessedWrongCharacter(word ,guessedCharacter);
        }
    }
}
