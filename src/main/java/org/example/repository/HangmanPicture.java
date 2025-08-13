package org.example.repository;

public class HangmanPicture {
    private static final String[] PICTURES = {
        """
        ________
        |/     |
        |
        |
        |
        |
        |
        """, """
        ________
        |/     |
        |      O
        |
        |
        |
        |
        """, """
        ________
        |/     |
        |      O
        |      |
        |
        |
        |
        """, """
        ________
        |/     |
        |      O
        |     /|
        |
        |
        |
        """, """
        ________
        |/     |
        |      O
        |     /|\\
        |
        |
        |
        """, """
        ________
        |/     |
        |      O
        |     /|\\
        |     /
        |
        |
        """, """
        ________
        |/     |
        |      O
        |     /|\\
        |     / \\
        |
        |
        """
    };

    public static void printPicture(int errorCount) {

        if (errorCount <= 0 || errorCount > PICTURES.length) {
            throw new IllegalArgumentException("Количество ошибок не должно превышать " + PICTURES.length);
        }

        System.out.println(PICTURES[errorCount - 1]);
    }
}
