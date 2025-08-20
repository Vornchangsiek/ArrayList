package edu.pip.learn.java.example;

import java.util.ArrayList;
import java.util.Scanner;

public class IntegerReader {

	public static void main(String[] args) {
		// Create an object of IntegerReader
		IntegerReader intReader = new IntegerReader();
		intReader.run();//Call the run() method to start the program
		
	}
			public void run() {
				ArrayList<Integer> intNumbers = getIntegerNumbers();//Call method to get of integer from user input
				printOutIntegerNumbers(intNumbers);//Call method to print the list of integer
				
		}
			
			public void printOutIntegerNumbers(ArrayList<Integer> intNumbers) {
				
				//Print how many numbers user entered
				System.out.println("The number of integer numbers from you: " +intNumbers.size());
				
				//Loop through all number and print them one by one
				for(Integer currentInteger:intNumbers) {
					System.out.println(currentInteger);
				}
			}
			
			public ArrayList<Integer> getIntegerNumbers(){
				
				ArrayList<Integer> intNumbers = new ArrayList<Integer>();
				
				//Ask the user to type number in one line, separated by spaces 
				System.out.println("Put integer numbers in one line (seperator is space): ");
				
				Scanner myScanner = new Scanner(System.in);
				
				String lineWithMultipleIntegerNumbers = myScanner.nextLine();
				for(String currentStringNumber:lineWithMultipleIntegerNumbers.split(" ")) {
						intNumbers.add(Integer.parseInt(currentStringNumber));
				}
				
				myScanner.close();//Close the scanner
				
				return intNumbers; //Return the list of integer
				
			}

	}


