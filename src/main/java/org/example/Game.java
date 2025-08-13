package org.example;

import org.example.exception.LetterWasAlreadyOpenException;
import org.example.repository.Dictionary;
import org.example.repository.HangmanPicture;
import org.example.repository.HiddenWord;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Game {

    private static final int MAX_ERROR_COUNT = 7;

    private static final char START_GAME_CHAR = 'y';
    private static final char QUIT_GAME_CHAR = 'n';

    private static final Pattern INPUT_LETTER_PATTERN = Pattern.compile("[а-яА-ЯёЁ]");

    private Scanner scanner;
    private final Dictionary dictionary = new Dictionary();

    public Game() {
        this.scanner = new Scanner(System.in);
    }

    public void startNewGame() {
        System.out.println();

        while (true) {
            if (! this.shouldStartNewGame()) {
                scanner.close();
                break;
            }

            HiddenWord hiddenWord = new HiddenWord(this.dictionary.getRandomWord());
            System.out.println("Загадано слово: " + hiddenWord.getWordWithOpenLetters());

            int errorCount = 0;
            boolean wordIsCompletelyOpen = false;

            while (errorCount < MAX_ERROR_COUNT && !wordIsCompletelyOpen) {

                System.out.println("Введите букву: ");

                String inputLetter = scanner.nextLine().toLowerCase();

                Matcher matcher = INPUT_LETTER_PATTERN.matcher(inputLetter);

                if (!matcher.matches()) {
                    System.err.println("Некорректный ввод. Попробуйте снова");
                    continue;
                }

                boolean openLetterResult;

                try {
                    openLetterResult = hiddenWord.openLetter(inputLetter.charAt(0));
                } catch (LetterWasAlreadyOpenException e) {
                    System.err.println(e.getMessage());
                    continue;
                }

                if (!openLetterResult) {
                    System.out.println("Буквы " + inputLetter + " нет в слове");
                    errorCount++;

                    HangmanPicture.printPicture(errorCount);

                }

                wordIsCompletelyOpen = hiddenWord.getNotOpenedLetters() == 0;

                System.out.println("Слово: " + hiddenWord.getWordWithOpenLetters() + " Ошибок: " + errorCount);
            }

            if (errorCount >= MAX_ERROR_COUNT) {
                System.out.println("ВЫ ПРОИГРАЛИ. Было загадано слово " + hiddenWord.getWord());
            } else {
                System.out.println("ВЫ ВЫИГРАЛИ");
            }

        }
        System.out.println("Игра завершена");
    }


    private boolean shouldStartNewGame() {
        System.out.println("Вы хотите начать новую игру (Y/N)?");

        while (true) {
            String input = scanner.nextLine().toLowerCase().trim();

            if (input.equals(String.valueOf(QUIT_GAME_CHAR))) {
                return false;
            } 
            
            if (input.equals(String.valueOf(START_GAME_CHAR))) {
                return true;
            } 
            
            System.err.println("Ошибка. Пожалуйста введите Y или N");
        }
    }

}
