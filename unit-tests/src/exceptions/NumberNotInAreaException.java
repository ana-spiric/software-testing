package exceptions;

/**
 * <h1>Exception - Number not in area</h1>
 * This class extends Exception class and it represents exception that is throw if chosen number is out of defined area.
 * @author Ana Klasnja
 * @since 2023-5-12
 *
 */
public class NumberNotInAreaException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * This is constructor of exception NumberNotInAreaException.
	 * It returns the warning message.
	 */
	public NumberNotInAreaException() {
		super("Number is out of area.");
	}
}
