import java.util.InputMismatchException;

/*
 * Class: CMSC 203
 * Instructor: Professor Aygun
 * Description: Our custom exception class that extends InputMismatchException, used for more specific occasions
 * Due: 12/8/2026
 * Platform/Compiler: EclipseJAVA IDE
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Jamshed Kalsi
 */

// Custom exception class for input mismatches
// Student Code

public class CustomInputMismatchException extends InputMismatchException{
	public CustomInputMismatchException() {
		super("Error - Mismatched Inputs");
	}
	
	public CustomInputMismatchException(String expectedType, String recievedType) {
		super(String.format("Error - Expected a %s input - Recieved %s", expectedType, recievedType));
	}
	
	public CustomInputMismatchException(int entered) {
		super(String.format("Error - %d is not a valid option.", entered));
	}
}
