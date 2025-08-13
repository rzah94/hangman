package org.example.repository;

import org.example.exception.LetterWasAlreadyOpenException;

import java.util.HashSet;
import java.util.Set;

public class HiddenWord {
    private final String word;
    private final Set<Character> openLetters = new HashSet<>();

    public HiddenWord(String word) {
        this.word = word;
    }

    /**
     *
     * @return True, если буква не была ранее открыта и присутствует в слове.
     * False - если буква не была ранее открыта и отсутствует в слове
     */
    public boolean openLetter(char letter) throws LetterWasAlreadyOpenException {
        if (openLetters.contains(letter)) {
            throw new LetterWasAlreadyOpenException("Буква \"" + letter + "\" уже открыта");
        } else {
            openLetters.add(letter);
        }
        return word.contains(String.valueOf(letter));
    }

    public String getWord() {
        return word;
    }

    public String getWordWithOpenLetters() {
        StringBuilder stringBuilder = new StringBuilder();

        for (int i = 0; i < word.length(); i++) {

            char letter = word.charAt(i);

            if (openLetters.contains(letter)) {
                stringBuilder.append(letter);
            } else {
                stringBuilder.append("*");
            }
        }

        return stringBuilder.toString();
    }

    public int getNotOpenedLetters() {
        int count = 0;

        for (int i = 0; i < word.length(); i++) {

            char letter = word.charAt(i);

            if (! openLetters.contains(letter)) {
                count++;
            }
        }

        return count;
    }
}
