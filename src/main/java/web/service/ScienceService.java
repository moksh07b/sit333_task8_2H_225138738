package web.service;

public class ScienceService {

    public static double calculateForce(String massInput, String accelerationInput) {
        try {
            double mass = Double.parseDouble(massInput);
            double acceleration = Double.parseDouble(accelerationInput);

            if (mass < 0 || acceleration < 0) {
                return Double.NaN;
            }

            return mass * acceleration;

        } catch (NumberFormatException | NullPointerException e) {
            return Double.NaN;
        }
    }

    public static boolean isCorrectAnswer(double calculatedAnswer, String userAnswer) {
        try {
            if (Double.isNaN(calculatedAnswer)) {
                return false;
            }

            double answer = Double.parseDouble(userAnswer);
            return calculatedAnswer == answer;

        } catch (NumberFormatException | NullPointerException e) {
            return false;
        }
    }
}