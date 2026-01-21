import java.util.Random;
import java.util.Scanner;
public class GuessMyNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();
        int number = random.nextInt(100) + 1;
        int tries = 0;
        boolean guessed = false;
        while (tries < 3 && guessed == false) {
            System.out.print("guess a number between 1 and 100: ");
            int guess = in.nextInt();
            tries++;
            if (guess == number) {
                System.out.println("correct.");
                guessed = true;
            } else {
                if (guess < number) {
                    System.out.println("Too low");
                } else {
                    System.out.println("Too high");
                }
                System.out.println("You have " + (3 - tries) + " tries left.");
            }
        }
        if (guessed == false) {
            System.out.println("The number was: " + number);
        }
    }
}
