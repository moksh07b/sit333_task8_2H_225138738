package web.service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class DateUtilityService {

    public static String assignmentResubmissionDeadline(String submissionDate) {
        try {
            LocalDate date = LocalDate.parse(submissionDate);
            return date.plusDays(14).toString();
        } catch (DateTimeParseException | NullPointerException e) {
            return "Invalid";
        }
    }

    public static String warrantyPurchaseDate(String expiryDate) {
        try {
            LocalDate date = LocalDate.parse(expiryDate);
            return date.minusDays(365).toString();
        } catch (DateTimeParseException | NullPointerException e) {
            return "Invalid";
        }
    }

    public static boolean isCorrectAnswer(String calculatedAnswer, String userAnswer) {
        if (calculatedAnswer == null || userAnswer == null) {
            return false;
        }

        return calculatedAnswer.equals(userAnswer.trim());
    }
}