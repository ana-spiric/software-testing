package classTest;

import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import java.util.stream.Stream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import exceptions.NotSupportedOperationException;
import exceptions.NumberNotInAreaException;

import static org.hamcrest.core.Is.is;
import static org.hamcrest.core.AnyOf.anyOf;
import static org.hamcrest.core.IsNot.not;
import static org.hamcrest.Matchers.*;


import projectClass.CalculatorAdvanced;


class CalculatorAdvancedTest {
	
	private CalculatorAdvanced advanced = new CalculatorAdvanced();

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
	void testCalculatorAdvanced() {
		assertThat(advanced, notNullValue());
	}

	
	
	@ParameterizedTest
	@MethodSource("metodaAdvanced")
	void testCalculateAdvanced(Double currentValue, char action, Double result) throws Exception {
		try {
			advanced.setCurrentValue(currentValue);
			advanced.calculateAdvanced(action);
			assertThat(advanced.getCurrentValue(), is(result));
		}
		catch(NotSupportedOperationException e) {
			assertThat(action, not(anyOf(is('0'), is('1'), is('2'), is('3'), is('4'), is('5'), is('6'), is('7'), is('8'), is('9'), is('!'))));
		}
		catch(NumberNotInAreaException e) {
			assertThat(currentValue, anyOf(is(lessThan(0.0)), is(greaterThan(10.0))));
		}
	}

	private static Stream<Arguments> metodaAdvanced() {
		return Stream.of(
				Arguments.of(2.0, '3', 8.0),
				Arguments.of(-3.0, '2', 9.0),
				Arguments.of(-3.0, '3', -27.0),
				Arguments.of(4.0, '0', 1.0),
				Arguments.of(-3.0, '0', 1.0),
				Arguments.of(0.0, '0', 1.0),
				Arguments.of(2.0, '9', 512.0),
				
				Arguments.of(5.0, '!', 120.0),
				Arguments.of(0.0, '!', 1.0),
				Arguments.of(10.0, '!', 3628800.0),
				
				Arguments.of(-1.0, '!', 0.0),
				Arguments.of(10.0, 'x', 10.0)
				);
	}
	
	
	
	@ParameterizedTest
	@MethodSource("metodaCharacteristic")
	void testHasCharacteristic(Double currentValue, char action, Boolean result) throws Exception {
		try {
			advanced.setCurrentValue(currentValue);
			assertThat(advanced.hasCharacteristic(action), is(result));
		}
		catch(NotSupportedOperationException e) {
			assertThat(action, not(anyOf(is('A'), is('P'))));
		}
		catch(NumberNotInAreaException e) {
			assertThat(currentValue, is(lessThanOrEqualTo(0.0)));
		}
		
	}
	
	private static Stream<Arguments> metodaCharacteristic() {
		return Stream.of(
				Arguments.of(153.0, 'A', true),
				Arguments.of(1634.0, 'A', true),
				Arguments.of(124.0, 'A', false),
				
				Arguments.of(6.0, 'P', true),
				Arguments.of(28.0, 'P', true),
				Arguments.of(63.0, 'P', false),
				
				Arguments.of(63.0, 'x', false),
				Arguments.of(-18.0, 'P', false),
				Arguments.of(0.0, 'P', false)
				
				);
	}
	
	
}
