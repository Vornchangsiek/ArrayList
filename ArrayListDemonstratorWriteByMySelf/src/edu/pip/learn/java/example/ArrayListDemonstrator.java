package edu.pip.learn.java.example;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListDemonstrator {

	public static void main(String[] args) {
		// Create an instance of this class 
		ArrayListDemonstrator demonstrator = new ArrayListDemonstrator();
		
		demonstrator.run();
		

	}
	
	private void run() {
		
		ArrayList<String> toDoList = new ArrayList<String>();
		 // Inform the user how to enter items
		System.out.println("Enter items for the list, when promted.");
		
		boolean done = false;//Control variable for the input loop
		
		Scanner keyboard = new Scanner (System.in);//Scanner to read lines from standard input (Keyboard)
		while(!done) { //Loop until done becomes true
			System.out.println("Type an entry:");// Prompt the user for a single list entry
			String entry = keyboard.nextLine();
			toDoList.add(entry);
			System.out.println("More items for the list? ");// Ask the user whether they want to enter more items
			String ans = keyboard.nextLine();
			if(!ans.equalsIgnoreCase("yes"))
					done = true;
			
		}
		
		System.out.println("The list contains:");// After input loop ends, print the header for the list output
		
		int listSize = toDoList.size();
		for (int position = 0; position < listSize; position++)
			System.out.println(toDoList.get(position));
		
		keyboard.close();//Close the Scanner
		
	}

}
