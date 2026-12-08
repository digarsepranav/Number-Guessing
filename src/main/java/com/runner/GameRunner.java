package com.runner;

import com.Enum.Difficulty;
import com.Enum.GuessResult;
import com.service.GameService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.InputMismatchException;
import java.util.Scanner;

@Component
public class GameRunner implements CommandLineRunner {
    private final GameService gameService;

    public GameRunner(GameService gameService) {
        this.gameService = gameService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Welcome to the Arena! ");
        System.out.println();

        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You will get some chances to guess the correct number.");
        System.out.println();

        Scanner sc = new Scanner(System.in);

        int n = 0;
        boolean validN = false;
        while(!validN) {
            System.out.println("Choose the difficulty: 1. EASY, 2. MEDIUM, 3. HARD");

            if (!sc.hasNext()) {
                System.out.println("Input stream is closed. Exiting the game ");
                return;
            }
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                if (n > 0 && n < 4) {
                    validN = true;
                }
                else {
                    System.out.println("Choose between 1 to 3");
                }
            }
            else {
                System.out.println("Choose 1/2/3 only! ");
                sc.next();
            }
        }
        String choice = switch (n) {
            case 1 -> "EASY";
            case 2 -> "MEDIUM";
            case 3 -> "HARD";
            default -> throw new IllegalStateException("Unexpected value: " + n);
        };

        Difficulty difficulty = Difficulty.valueOf(choice.toUpperCase());
        int chances = difficulty.getChances();

        System.out.println("You selected : " + choice);
        System.out.println("You have : " + chances + " chances.");

        int num = gameService.generateNumber();

        boolean wins = false;

        for (int i = 1; i <= chances; i++) {
            int guess = 0;
            boolean valid = false;
            while (!valid) {
                System.out.println("Enter your guess : ");
                if (!sc.hasNext()) {
                    System.out.println("Input stream closed. Exiting game.");
                    return;
                }
                if (sc.hasNextInt()) {
                    guess = sc.nextInt();
                    if (guess >= 1 && guess <= 100) {
                        valid = true;
                    }
                    else {
                        System.out.println("Guess must be between 1 and 100");
                    }
                }
                else {
                    System.out.println("Please enter a valid integer");
                    sc.next();
                }
            }
            GuessResult guessResult = gameService.checkGame(guess, num);

            if (guessResult == GuessResult.CORRECT) {
                wins = true;
                System.out.println("Congrats! You've won the game in " + i + " attempts");
                break;
            } else if (guessResult == GuessResult.TOO_HIGH) {
                System.out.println("The guess is too high");
                int left = chances - i;
                System.out.println("You've " + left + " chances left.");
            } else {
                System.out.println("The guess is too low");
                int left = chances - i;
                System.out.println("You've " + left + " chances left.");
            }
        }
        if (!wins) {
            System.out.println("The correct number was " + num);
            System.out.println("Better luck next time! ");
        }
    }
}
