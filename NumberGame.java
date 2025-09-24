package task1;

import java.util.Random;
import java.util.Scanner;

public class NumberGame {  
      public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Random ran=new Random();
		
		boolean playAgain=true;
		int round=1;
		
		while (playAgain) {
			int numToGuess=ran.nextInt(100)+1;
			
			int attempts=0;
			int maxAttempts=7;
			System.out.println("Round"+round+":Guess the number between 1to 100");
			
			boolean guessedCorrectly=false;
			while (attempts<maxAttempts) {
				System.out.println("enter guessed number:");
				int userGuess=sc.nextInt();
				  attempts++;
				if(userGuess==numToGuess) {
					System.out.println("Correct! you guessed the number in"+attempts+"attempts");
					guessedCorrectly=true;
					break;
				}
				else if(userGuess>numToGuess) {
					System.out.println("Too high! try again!");
					
				}
				else {
					System.out.println("Too low! try again!");
				}
				
			}
			if (!guessedCorrectly) {
				System.out.println("you have used all attempts.the number was:"+numToGuess);
				}
			     System.out.print("Do you want to play again?yes/no:");
			        String resp=sc.next();
			        playAgain=resp.equalsIgnoreCase("yes");
			               round++;
		}
		System.out.println("thanks for playing the nymber game:");
		    sc.close();
      }	
	
     
}
