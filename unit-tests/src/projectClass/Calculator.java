package projectClass;
import exceptions.*;

/**
 * <h1>Calculator</h1>
 * This is class Calculator which allows us to perform some operations on operands.
 * Class contains one private attribute, currentValue, which represents left operand in all operations.
 * @author Ana Klasnja
 * @since 2023-5-12
 */

public class Calculator {

	private Double currentValue;
	
	/**
	 * This method sets the value of private attribute currentValue to the value passed by parameter value.
	 * @param value This is parameter that represents passed value.
	 */
	public void setCurrentValue(Double value) {
		this.currentValue = value;
	}
	
	
	/**
	 * This method returns the value of private attribute currentValue.
	 * @return Double This is the type of value that this method returns.
	 */
	public Double getCurrentValue() {
		return this.currentValue;
	}
	
	
	/**
	 * This is constructor of class Calculator.
	 * This Constructor creates object of class Calculator and sets the value of attribute currentValue to 0.0.
	 */
	public Calculator() {
		setCurrentValue(0.0);
	}
	
	/**
	 * This method performs the operation that is specified by parameter operator.
	 * The operation is performed on two operands and places the result to first operand.
	 * First operand is attribute currentValue, and second operand is passed by parameter value.
	 * This method can throw Exceptions if needed.
	 * @param value This parameter represents the second operand.
	 * @param operator This parameter represents the operation that needs to be performed.
	 * @throws DivisionByZeroException This exception is thrown if second operand is zero and operation is division.
	 * @throws NotSupportedOperationException This exception is thrown if operation that is passed by parameter operator is not valid.
	 */
	public void calculate(Double value, char operator) throws DivisionByZeroException, NotSupportedOperationException {
		
		if(operator == '+') 
			setCurrentValue(getCurrentValue() + value);
		
		else if(operator == '-') 
			setCurrentValue(getCurrentValue() - value);
		
		else if(operator == '*') {
			if(getCurrentValue() == 0 || value ==0)
				setCurrentValue(0.0);
			else setCurrentValue(getCurrentValue() * value);
		}	
		 
		else if(operator == '/') { 
			if(value == 0.0)
				throw new DivisionByZeroException();
			else
				setCurrentValue(getCurrentValue() / value);
		}
		else
			throw new NotSupportedOperationException();
		
	}
}
