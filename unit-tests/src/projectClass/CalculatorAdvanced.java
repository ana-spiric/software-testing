package projectClass;
import exceptions.*;

/**
 * <h1>Advanced Calculator</h1>
 * This is class CalculatorAdvanced which extends class Calculator with additional operations. 
 * @author Ana Klasnja
 * @since 2023-5-12
 *
 */

public class CalculatorAdvanced extends Calculator {

	/**
	 * This is constructor of class CalculatorAdvanced.
	 * @see Calculator
	 */
	public CalculatorAdvanced() {
		super();
	}
	
	/**
	 * This is method that receives one parameter, action, and depending on the value of this parameter different methods are called.
	 * This advanced calculator can calculate the power of number or factorial, and it can throw Exceptions if needed.
	 * @param action The value of this parameter determines which action will be performed.
	 * @throws NotSupportedOperationException This exception is thrown if operation that is passed by parameter action is not valid. 
	 * @throws NumberNotInAreaException This exception is thrown if the value of attribute currentValue is out of allowed range.
	 */
	public void calculateAdvanced(char action) throws NumberNotInAreaException, NotSupportedOperationException {
		if(action >= '0' && action <= '9')
			setCurrentValue((double) pow(getCurrentValue().intValue(), Character.getNumericValue(action)));
		else if(action == '!') {
			if(getCurrentValue() >= 0.0 && getCurrentValue() <= 10.0)
				setCurrentValue((double) factoriel(getCurrentValue().intValue()));
			else 
				throw new NumberNotInAreaException();
		}
		else
			throw new NotSupportedOperationException();
	}
	
	/**
	 * This method calculates the power of number. 
	 * Method receives two parameters, number and exp, and than returns the value of number to the power of exp.
	 * This method is used in another method in this class.
	 * @param number This parameter represents the number whose power the method calculates (it is the base). 
	 * @param exp This parameter represents the exponent of number.
	 * @return int This is the type of value that this method returns (power of number).
	 */
	private int pow(int number, int exp) {
		int result = 1;
		while(exp != 0) {
			result = result * number;
			--exp;
		}
		return result;
	}
	
	/**
	 *This private method is recursive and it returns the factorial of value that is passed by parameter number.
	 *This method is used in another method in this class.
	 *@param number 
	 *@return int This is the type of value that this method returns (factorial of number).
	 */
	private int factoriel(int number) {
		if(number == 0) 
			return 1;
		else 
			return(number * factoriel(number - 1));
	}
	
	/**
	 * This method receives one parameter, value, and depending on its value different methods are performed.
	 * Operations that can be performed are checking if value of attribute currentValue is perfect and checking if that value is Armstrong's number.
	 * This method can throw different exceptions if needed.
	 * @param value The value of this parameter determines which action will be performed.
	 * @return boolean This is the type of value that this method returns.
	 * @throws NumberNotInAreaException This exception is thrown if the value of attribute currentValue is out of allowed range.
	 * @throws NotSupportedOperationException This exception is thrown if operation that is passed by parameter value is not valid.
	 */
	public Boolean hasCharacteristic(char value) throws NumberNotInAreaException, NotSupportedOperationException {
		if(getCurrentValue() <= 0)
			throw new NumberNotInAreaException();
		if(value == 'A')
			return isArmstrong(getCurrentValue().intValue());
		else if(value == 'P')
			return isPerfect(getCurrentValue().intValue());
		else 
			throw new NotSupportedOperationException();
	}
	
	/**
	 * This private method receives one parameter, number, and then checks if that number is Armstrong's number. If it is, then true value is returned.
	 * This method is used in another method in this class.
	 * @param number On this parameter operation is performed.
	 * @return boolean This is the type of value that this method returns (true when number is Armstrong's).
	 */
	private boolean isArmstrong(int number) {
		int value = number;
		int brDigits = 0;
		while(value != 0) {
			value = value / 10;
			++brDigits;
		}
		value = number;
		int sum = 0;
		while(value > 0) {
			int b = value % 10;
			sum = sum + pow(b, brDigits);
			value = value / 10;
		}
		if(number == sum)
			return true;
		else 
			return false;
	}
	
	/**
	 * This private method receives one parameter, number, and then checks if that number is perfect. If it is, then true value is returned.
	 * This method is used in another method in this class.
	 * @param number On this parameter operation is performed.
	 * @return boolean This is the type of value that this method returns (true when number is perfect).
	 */
	private boolean isPerfect(int number) {
		int sum = 0;
		int value = number;
		for(int i = 1; i < value; i++) {
			if(value % i == 0)
				sum = sum + i;
		}
		if(sum == number)
			return true;
		else 
			return false;
	}
}
