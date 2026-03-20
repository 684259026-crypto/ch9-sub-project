import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Random;

public class GuessNumber {
    public static void main(String[] args) {
        Random random = new Random();
        int targetNumber = random.nextInt(100) + 1; // เลขที่สุ่มได้
        
        // ใช้ try-with-resources เพื่อปิด Scanner อัตโนมัติ
        try (Scanner sc = new Scanner(System.in)) {
            boolean isCorrect = false;
            int count = 0;
            final int MAX_GUESSES = 7; // กำหนดจำนวนครั้งสูงสุดที่ทายได้

            System.out.println("Welcome to the Guessing Game!");
            
            while (!isCorrect && count < MAX_GUESSES) {
                System.out.print("Guess the number (1-100) | Remaining: " + (MAX_GUESSES - count) + " : ");
                
                int userGuess = sc.nextInt();
                count++;

                if (userGuess < targetNumber) {
                    System.out.println("Too low! Try again.");
                } else if (userGuess > targetNumber) {
                    System.out.println("Too high! Try again.");
                } else {
                    System.out.println("Congratulations! You've guessed the number in " + count + " tries!");
                    isCorrect = true;
                }

                // เช็คว่าถ้าใช้โควตาหมดแล้วแต่ยังทายไม่ถูก
                if (count == MAX_GUESSES && !isCorrect) {
                    System.out.println("Game over! The number was: " + targetNumber);
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a valid integer.");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}