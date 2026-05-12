package web.service;

public class MathQuestionService {

	/**
	 * Calculate Q1 result.
	 * @param number1
	 * @param number2
	 * @return
	 */
	public static double q1Addition(String number1, String number2) {
		try {
			double result = Double.valueOf(number1) + Double.valueOf(number2);
			return result;
		}catch(Exception e) {
			return Double.NaN;
		}
	}
	
	/**
	 * Calculate Q2 result.
	 * @param number1
	 * @param number2
	 * @return
	 */
	public static double q2Subtraction(String number1, String number2) {
		try {
			double result = Double.valueOf(number1) - Double.valueOf(number2);
			return result;
		}catch(Exception e) {
			return Double.NaN;
		}
	}
	
	public static double q3Multiplication(String number1, String number2) {
		try {
			return Double.valueOf(number1) * Double.valueOf(number2);
		} catch (Exception e) {
			return Double.NaN;
		}
	}
	
	
	public static boolean isCorrectAnswer(double calculatedResult, String userResult) {
		try {
			double userAnswer = Double.valueOf(userResult);
			return Double.compare(calculatedResult, userAnswer) == 0;
		} catch (Exception e) {
			return false;
		}
	}
}
