package edu.pip.learn.java.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Collections;

public class DeepCopyTester {
	
	public static void main(String[] args) {
		// Create a DeepCopyTester object and run the demo
		DeepCopyTester tester = new DeepCopyTester();
		tester.run();

	}
	public void run(){
		
		// Use IntegerReader to get input from the user
		IntegerReader intReader = new IntegerReader();
		// Read integers from the user into intNumbers
		ArrayList<Integer> intNumbers =intReader.getIntegerNumbers();
		
		// intNumbersCopiedshallowly is NOT a new list. It is just another reference
        // to the same ArrayList object referenced by intNumbers.
		ArrayList<Integer> intNumbersCopiedshallowly = intNumbers;
		
		intReader.printOutIntegerNumbers(intNumbers);
		
		@SuppressWarnings("unchecked")
		ArrayList<Integer> intNumbersDeeplayCopied = (ArrayList<Integer>) intNumbers.clone();
		
		intNumbersCopiedshallowly.add(0);
		
		Collections.sort(intNumbersDeeplayCopied ); // 6) Sort the cloned copy only
		
		// 7) Print the original list again (now it includes the appended 0)
		intReader.printOutIntegerNumbers(intNumbers);
		
		System.out.println("Sorted ArrayList: ");
		
		intReader.printOutIntegerNumbers(intNumbersDeeplayCopied);
		
	}

}
