package web.service;

import org.junit.Assert;
import org.junit.Test;

public class TestDateUtilityService {

    @Test
    public void testAssignmentResubmissionNormalDate() {
        Assert.assertEquals(
            "2026-05-29",
            DateUtilityService.assignmentResubmissionDeadline("2026-05-15")
        );
    }

    @Test
    public void testAssignmentResubmissionMonthBoundary() {
        Assert.assertEquals(
            "2026-06-08",
            DateUtilityService.assignmentResubmissionDeadline("2026-05-25")
        );
    }

    @Test
    public void testAssignmentResubmissionYearBoundary() {
        Assert.assertEquals(
            "2027-01-08",
            DateUtilityService.assignmentResubmissionDeadline("2026-12-25")
        );
    }

    @Test
    public void testAssignmentResubmissionLeapYear() {
        Assert.assertEquals(
            "2024-02-29",
            DateUtilityService.assignmentResubmissionDeadline("2024-02-15")
        );
    }

    @Test
    public void testAssignmentResubmissionInvalidDate() {
        Assert.assertEquals(
            "Invalid",
            DateUtilityService.assignmentResubmissionDeadline("invalid-date")
        );
    }

    @Test
    public void testAssignmentResubmissionEmptyDate() {
        Assert.assertEquals(
            "Invalid",
            DateUtilityService.assignmentResubmissionDeadline("")
        );
    }

    @Test
    public void testWarrantyPurchaseNormalDate() {
        Assert.assertEquals(
            "2025-12-31",
            DateUtilityService.warrantyPurchaseDate("2026-12-31")
        );
    }

    @Test
    public void testWarrantyPurchaseLeapYearBoundary() {
        Assert.assertEquals(
            "2024-01-01",
            DateUtilityService.warrantyPurchaseDate("2024-12-31")
        );
    }

    @Test
    public void testWarrantyPurchaseInvalidDate() {
        Assert.assertEquals(
            "Invalid",
            DateUtilityService.warrantyPurchaseDate("31/12/2026")
        );
    }

    @Test
    public void testCorrectAnswerWithWhitespace() {
        Assert.assertTrue(
            DateUtilityService.isCorrectAnswer("2026-05-29", " 2026-05-29 ")
        );
    }

    @Test
    public void testIncorrectAnswer() {
        Assert.assertFalse(
            DateUtilityService.isCorrectAnswer("2026-05-29", "2026-05-28")
        );
    }
}