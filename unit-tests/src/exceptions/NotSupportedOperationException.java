package exceptions;

/**
 * <h1>Exception - Operation not supported</h1>
 * This class extends Exception class and it represents exception that is throw if user tries to perform operation that is not supported.
 * @author Ana Klasnja
 * @since 2023-5-12
 *
 */
public class NotSupportedOperationException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * This is constructor of exception NotSupportedOperationException.
	 * It returns the warning message.
	 */
	public NotSupportedOperationException() {
		super("Operation not valid.");
	}
}
