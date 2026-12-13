package exceptions;

/**
 * <h1>Exception - Division by zero</h1>
 * This class extends Exception class and it represents exception that is throw if user tries to perform division by zero.
 * @author Ana Klasnja
 * @since 2023-5-12
 *
 */
public class DivisionByZeroException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * This is constructor of exception DivisionByZeroException.
	 * It returns the warning message.
	 */
	public DivisionByZeroException() {
		super("Division by zero. Not allowed.");
	}
}
