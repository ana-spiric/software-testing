package classTest;

import java.util.stream.Stream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import exceptions.DivisionByZeroException;
import exceptions.NotSupportedOperationException;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.Is.is;
import static org.hamcrest.core.AnyOf.anyOf;
import static org.hamcrest.core.IsNot.not;
import static org.hamcrest.CoreMatchers.notNullValue;
import projectClass.Calculator;

class CalculatorTest {

	private Calculator calculator = new Calculator();
	
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testSetCurrentValue() {
		calculator.setCurrentValue(2.0);
		assertThat(calculator.getCurrentValue(), is(2.0));
	}

	@Test
	void testGetCurrentValue() {
		assertThat(calculator.getCurrentValue(), is(0.0));
	}

	@Test
	void testCalculator() {
		assertThat(calculator, notNullValue());
	}

	@ParameterizedTest
	@MethodSource("metodaCalculator")
	void testCalculate(Double currentValue, Double value, char operator, Double result) throws Exception {
		try {
			calculator.setCurrentValue(currentValue);
			calculator.calculate(value, operator);
			assertThat(calculator.getCurrentValue(), is(result));
		}
		catch(DivisionByZeroException e) {
			assertThat(value, is(Double.valueOf(0)));
			assertThat(operator, is('/'));
		}
		catch(NotSupportedOperationException e) {
			assertThat(operator, not(anyOf(is('+'), is('-'), is('*'), is('/'))));
		}
	}
	
	
	private static Stream<Arguments> metodaCalculator() {
		return Stream.of(
				Arguments.of(1.0, 1.0, '+', 2.0),
				Arguments.of(4.0, -3.0, '+', 1.0),
				Arguments.of(-3.0, 4.0, '+', 1.0),
				Arguments.of(-3.0, -3.0, '+', -6.0),
				
				Arguments.of(2.0, 1.0, '-', 1.0),
				Arguments.of(2.0, -1.0, '-', 3.0),
				Arguments.of(-1.0, 2.0, '-', -3.0),
				Arguments.of(-2.0, -2.0, '-', 0.0),
				
				Arguments.of(2.0, 2.0, '*', 4.0),
				Arguments.of(2.0, -3.0, '*', -6.0),
				Arguments.of(-2.0, 3.0, '*', -6.0),
				Arguments.of(-2.0, -3.0, '*', 6.0),
				Arguments.of(0.0, 3.0, '*', 0.0),
				Arguments.of(-3.0, 0.0, '*', 0.0),
				
				Arguments.of(4.0, 2.0, '/', 2.0),
				Arguments.of(-4.0, 1.0, '/', -4.0),
				Arguments.of(6.0, -2.0, '/', -3.0),
				Arguments.of(-10.0, -5.0, '/', 2.0),
				Arguments.of(0.0, 2.0, '/', 0.0),
				
				Arguments.of(-10.0, 0.0, '/', 2.0),
				Arguments.of(0.0, 2.0, '@', 0.0)
				);
	}
}
