package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Dictionary {

    private final List<String> words = new ArrayList<>();
    private final Random random = new Random();

    public Dictionary() {
        try (Scanner scanner = new Scanner(getClass().getResourceAsStream("/nounsDictionary.txt"))) {

            if (scanner == null){
                throw new RuntimeException("Файл nounsDictionary.txt не найден!");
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
