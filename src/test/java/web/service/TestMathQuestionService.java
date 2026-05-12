package web.service;

import org.junit.Assert;
import org.junit.Test;

public class TestMathQuestionService {

	// Q1 Addition - valid inputs
	@Test
	public void testQ1AdditionValidNumbers() {
		double result = MathQuestionService.q1Addition("2", "3");
		Assert.assertEquals(5.0, result, 0.01);
	}

	// Q1 Addition - decimal inputs
	@Test
	public void testQ1AdditionDecimalNumbers() {
		double result = MathQuestionService.q1Addition("2.5", "3.5");
		Assert.assertEquals(6.0, result, 0.01);
	}

	// Q1 Addition - invalid input
	@Test
	public void testQ1AdditionInvalidInput() {
		double result = MathQuestionService.q1Addition("abc", "3");
		Assert.assertTrue(Double.isNaN(result));
	}

	// Q1 Addition - empty input
	@Test
	public void testQ1AdditionEmptyInput() {
		double result = MathQuestionService.q1Addition("", "3");
		Assert.assertTrue(Double.isNaN(result));
	}

	// Q2 Subtraction - valid inputs
	@Test
	public void testQ2SubtractionValidNumbers() {
		double result = MathQuestionService.q2Subtraction("10", "4");
		Assert.assertEquals(6.0, result, 0.01);
	}

	// Q2 Subtraction - negative result
	@Test
	public void testQ2SubtractionNegativeResult() {
		double result = MathQuestionService.q2Subtraction("4", "10");
		Assert.assertEquals(-6.0, result, 0.01);
	}

	// Q2 Subtraction - invalid input
	@Test
	public void testQ2SubtractionInvalidInput() {
		double result = MathQuestionService.q2Subtraction("10", "xyz");
		Assert.assertTrue(Double.isNaN(result));
	}

	// Q2 Subtraction - empty input
	@Test
	public void testQ2SubtractionEmptyInput() {
		double result = MathQuestionService.q2Subtraction("10", "");
		Assert.assertTrue(Double.isNaN(result));
	}

	// Q3 Multiplication - valid inputs
	@Test
	public void testQ3MultiplicationValidNumbers() {
		double result = MathQuestionService.q3Multiplication("4", "5");
		Assert.assertEquals(20.0, result, 0.01);
	}

	// Q3 Multiplication - zero input
	@Test
	public void testQ3MultiplicationWithZero() {
		double result = MathQuestionService.q3Multiplication("7", "0");
		Assert.assertEquals(0.0, result, 0.01);
	}

	// Q3 Multiplication - invalid input
	@Test
	public void testQ3MultiplicationInvalidInput() {
		double result = MathQuestionService.q3Multiplication("abc", "5");
		Assert.assertTrue(Double.isNaN(result));
	}

	// Q3 Multiplication - empty input
	@Test
	public void testQ3MultiplicationEmptyInput() {
		double result = MathQuestionService.q3Multiplication("", "5");
		Assert.assertTrue(Double.isNaN(result));
	}

	// Correct answer checking - true case
	@Test
	public void testIsCorrectAnswerTrue() {
		boolean result = MathQuestionService.isCorrectAnswer(10.0, "10");
		Assert.assertTrue(result);
	}

	// Correct answer checking - false case
	@Test
	public void testIsCorrectAnswerFalse() {
		boolean result = MathQuestionService.isCorrectAnswer(10.0, "9");
		Assert.assertFalse(result);
	}

	// Correct answer checking - invalid user answer
	@Test
	public void testIsCorrectAnswerInvalidInput() {
		boolean result = MathQuestionService.isCorrectAnswer(10.0, "abc");
		Assert.assertFalse(result);
	}

	// Correct answer checking - empty user answer
	@Test
	public void testIsCorrectAnswerEmptyInput() {
		boolean result = MathQuestionService.isCorrectAnswer(10.0, "");
		Assert.assertFalse(result);
	}
}