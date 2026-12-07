package com.service;

import com.Enum.GuessResult;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class GameService {
    public int generateNumber() {
        int num = ThreadLocalRandom.current().nextInt(100) + 1;
        return num;
    }
    public GuessResult checkGame(int guess, int secretNumber) {
        if (guess == secretNumber) {
            return GuessResult.CORRECT;
        }
        else if (guess < secretNumber) {
            return GuessResult.TOO_LOW;
        }
        else {
            return GuessResult.TOO_HIGH;
        }
    }
}
