package demo;
import java.util.*;

public class demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Welcome to the Number Guessing Game!");
		System.out.println("I'm thinking of a number between 1 and 100 you have to guess it.");
		System.out.println("Please select the difficulty level:\r\n" + 
				"1. Easy (10 chances)\r\n" + 
				"2. Medium (5 chances)\r\n" + 
				"3. Hard (3 chances)");
		System.out.print("Enter your choice: ");
		int choose=scanner.nextInt();
		int maxattempts=0;
		if (choose==1) {
			System.out.println("Great! You have selected the Easy difficulty level.\n"
					+ "Let's start the game!");
			maxattempts=10;
		}
		else if(choose==2) {
			System.out.println("Great! You have selected the Medium difficulty level.\n"
					+ "Let's start the game!");
			maxattempts=5;
		}
		else if (choose==3) {
			System.out.println("Great! You have selected the Hard difficulty level.\n"
					+ "Let's start the game!");
			maxattempts=3;
		}
		else {
			System.out.println("Choose the correct options");
		}
		double number=((Math.random())*100);
		int original=(int) number;
		System.out.print("Enter your guess: ");
		int guess=scanner.nextInt();
		int attempts = 0;
		while(maxattempts>=attempts) {
			if(original>guess) {
				System.out.println("Incorrect! The number is greater than "+guess);
				attempts++;
			}
			else if (original<guess) {
				System.out.println("Incorrect! The number is less than "+guess);
				attempts++;
			}
			else if (original==guess) {
				 System.out.println("Congratulations! You guessed the correct number in "+attempts+"attempts");
			}
			System.out.print("Enter your guess: ");
			guess=scanner.nextInt();
		}
		System.out.println("You are lost, you reached a maximum chance and the answer is "+original);
	}


}
