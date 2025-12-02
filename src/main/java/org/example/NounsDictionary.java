package org.example;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class NounsDictionary implements Dictionary{

    private final List<String> words = new ArrayList<>();
    private final Random random = new Random();

    public NounsDictionary(String filePath) {
        try (Scanner scanner = new Scanner(getClass().getResourceAsStream(filePath))) {

            if (scanner == null){
                System.out.println("Файл nounsDictionary.txt не найден!");
                System.out.println("Абсолютный путь к файлу: " + new File(filePath).getAbsolutePath());
            }

            while (scanner.hasNextLine()) {
                words.add(scanner.nextLine());

            }
        }
    }

    public String getRandomWord(){
        return words.get(random.nextInt(words.size()));
    }
}
