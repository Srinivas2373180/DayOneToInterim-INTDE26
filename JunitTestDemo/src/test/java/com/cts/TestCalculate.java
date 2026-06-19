

package com.cts;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import com.cts.service.Calculator;

@DisplayName("Calculator Tests")
public class TestCalculate {

	
	private Calculator calc;
	
	
	@BeforeEach
	public void setUp()
	{
		calc=new Calculator();
	}
	
	  @Test                                              
	    @DisplayName("Multiplication of positive numbers")  
	    void testMultiplyPositiveNumbers() {
	        assertEquals(20, calc.multiply(4, 5),     
	                "4 * 5 should equal 20");               
	    }

	    @RepeatedTest(5)                                    
	    @DisplayName("Multiplication with zero should return zero")
	    void testMultiplyWithZero() {
	        assertEquals(0, calc.multiply(0, 5), "0 * 5 should equal 0");
	        assertEquals(0, calc.multiply(5, 0), "5 * 0 should equal 0");
	    }

	    @Test
	    @DisplayName("Addition of positive numbers")
	    void testAddPositiveNumbers() {
	        assertEquals(9, calc.add(4, 5), "4 + 5 should equal 9");
	    }

	    @Test
	    @DisplayName("Division should work correctly")
	    void testDivision() {
	        assertEquals(2.5, calc.divide(5.0, 2.0), 0.001, "5.0 / 2.0 should equal 2.5");
	    }

	    @Test
	    @DisplayName("Division by zero should throw exception")
	    void testDivisionByZero() {

	    	assertThrows(IllegalArgumentException.class,() -> calc.divide(5.0, 0.0),
	            "Division by zero should throw IllegalArgumentException");
	    }
}
