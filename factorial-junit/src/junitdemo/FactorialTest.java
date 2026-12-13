package junitdemo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class FactorialTest {

	@Test
	public void testFactorial0() {
		assertEquals(1, Factorial.factorial(0));
	}

	@Test
	public void testFactorial12() {
		assertEquals(479001600, Factorial.factorial(12));
	}

	@Test
	public void testFactorialMinus1() {
		try {
			Factorial.factorial(-1);
			fail();
		} catch (Exception e) {
			if (e instanceof IllegalArgumentException) {
				assertTrue(true);
			} else {
				fail();
			}
		}
	}

	@Test
	public void testFactorial1() {
		assertEquals(1, Factorial.factorial(1));
	}

	@Test
	public void testFactorial11() {
		assertEquals(39916800, Factorial.factorial(11));
	}

	@Test
	public void testFactorial13() {
		try {
			Factorial.factorial(13);
			fail();
		} catch (Exception e) {
			if (e instanceof IllegalArgumentException) {
				assertTrue(true);
			} else {
				fail();
			}
		}
	}

	@Test
	public void testFactorial58() {
		try {
			Factorial.factorial(58);
			fail();
		} catch (Exception e) {
			if (e instanceof IllegalArgumentException) {
				assertTrue(true);
			} else {
				fail();
			}
		}
	}

	@Test
	public void testFactorialMinus10() {
		try {
			Factorial.factorial(-10);
			fail();
		} catch (Exception e) {
			if (e instanceof IllegalArgumentException) {
				assertTrue(true);
			} else {
				fail();
			}
		}
	}

	@Test
	public void testFactorial7() {
		assertEquals(5040, Factorial.factorial(7));
	}
}