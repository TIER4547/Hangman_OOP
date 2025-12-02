package org.example;

import java.util.ArrayList;

public class Hangman {

    private static final String[] PICTURES = {
            """
                                    _________
                                   |        |
                                   |        |
                                   |        ()
                                   |      
                                   |       
                                   |
                """,
            """
                                _________
                               |        |
                               |        |
                               |        ()
                               |        []
                               |       
                               |
                """,
            """
                                _________
                               |        |
                               |        |
                               |        ()
                               |        []\\
                               |          
                               |
                """,
            """
                                _________
                               |        |
                               |        |
                               |        ()
                               |       /[]\\
                               |       
                               |
                """,
            """
                                _________
                               |        |
                               |        |
                               |        ()
                               |       /[]\\
                               |          \\
                               |
                """,
            """
                                _________
                               |        |
                               |        |
                               |        ()
                               |       /[]\\
                               |       /  \\
                               |
                """
    };


    public void print(int pictureNumber){
        if (pictureNumber < 0 || pictureNumber > PICTURES.length){
            throw new RuntimeException("Картинки с таким номером не существует");
        }
        System.out.println(PICTURES[pictureNumber]);
    }

}
