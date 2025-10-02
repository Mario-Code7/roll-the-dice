package com.pluralsight;

public class RollingDice {
    public static void main(String[] args) {
     Dice dice = new Dice();
     int roll1, roll2;
     int twoCounter = 0;
     int fourCounter = 0;
     int sixthCounter = 0;
     int seventhCounter = 0;

        for (int i = 0; i < 100; i++) {
            roll1 = dice.Roll();
            roll2 = dice.Roll();
            int sum = roll1 + roll2;

            System.out.println("Roll" + i + ":" + roll1 + " - " + roll2 + "Sum: " + sum);

            if (sum == 2) {
                twoCounter++;
            } else if (sum == 4) {
                fourCounter++;
            } else if (sum == 6) {
                sixthCounter++;
            } else if (sum == 7) {
                seventhCounter++;
            }
        }
        System.out.println("Number of times the sum is 2: " + twoCounter);
        System.out.println("Number of times the sum is 4: " + fourCounter);
        System.out.println("Number of times the sum is 6: " + sixthCounter);
        System.out.println("Number of times the sum is 7: " + seventhCounter);
    }
}


