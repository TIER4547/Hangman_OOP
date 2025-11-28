package org.example;

public class Hangman {


    public void printHangman(int triesLeft){
        switch (triesLeft) {
            case 5:
                System.out.println("""
                                    _________
                                   |        |
                                   |        |
                                   |        ()
                                   |      
                                   |       
                                   |
                    """);
                break;
            case 4:
                System.out.println("""
                                _________
                               |        |
                               |        |
                               |        ()
                               |        []
                               |       
                               |
                """);
                break;
            case 3:
                System.out.println("""
                                _________
                               |        |
                               |        |
                               |        ()
                               |        []\\
                               |          
                               |
                """);
                break;
            case 2:
                System.out.println("""
                                _________
                               |        |
                               |        |
                               |        ()
                               |       /[]\\
                               |       
                               |
                """);
                break;
            case 1:
                System.out.println("""
                                _________
                               |        |
                               |        |
                               |        ()
                               |       /[]\\
                               |          \\
                               |
                """);
                break;
            case 0:
                System.out.println("""
                                _________
                               |        |
                               |        |
                               |        ()
                               |       /[]\\
                               |       /  \\
                               |
                """);
//                System.out.println(GAME_STATE_LOSE);
//                tries = false;
//                startGameRound = false;
                break;

        }

    }

}
