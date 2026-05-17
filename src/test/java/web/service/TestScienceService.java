package web.service;

import org.junit.Assert;
import org.junit.Test;

public class TestScienceService {

    @Test
    public void testForceNormalCase() {
        double result = ScienceService.calculateForce("10", "5");
        Assert.assertEquals(50.0, result, 0.01);
    }

    @Test
    public void testForceWithZeroMass() {
        double result = ScienceService.calculateForce("0", "5");
        Assert.assertEquals(0.0, result, 0.01);
    }

    @Test
    public void testForceWithZeroAcceleration() {
        double result = ScienceService.calculateForce("10", "0");
        Assert.assertEquals(0.0, result, 0.01);
    }

    @Test
    public void testForceWithDecimalValues() {
        double result = ScienceService.calculateForce("2.5", "4");
        Assert.assertEquals(10.0, result, 0.01);
    }

    @Test
    public void testForceWithNegativeMass() {
        double result = ScienceService.calculateForce("-5", "3");
        Assert.assertTrue(Double.isNaN(result));
    }

    @Test
    public void testForceWithNegativeAcceleration() {
        double result = ScienceService.calculateForce("5", "-3");
        Assert.assertTrue(Double.isNaN(result));
    }

    @Test
    public void testForceWithInvalidString() {
        double result = ScienceService.calculateForce("abc", "3");
        Assert.assertTrue(Double.isNaN(result));
    }

    @Test
    public void testForceWithEmptyInput() {
        double result = ScienceService.calculateForce("", "");
        Assert.assertTrue(Double.isNaN(result));
    }

    @Test
    public void testCorrectScienceAnswer() {
        Assert.assertTrue(
            ScienceService.isCorrectAnswer(50.0, "50")
        );
    }

    @Test
    public void testCorrectScienceAnswerWithDecimalTolerance() {
        Assert.assertTrue(
            ScienceService.isCorrectAnswer(50.0, "50.00")
        );
    }

    @Test
    public void testIncorrectScienceAnswer() {
        Assert.assertFalse(
            ScienceService.isCorrectAnswer(50.0, "45")
        );
    }

    @Test
    public void testScienceAnswerWithInvalidInput() {
        Assert.assertFalse(
            ScienceService.isCorrectAnswer(50.0, "abc")
        );
    }

    @Test
    public void testScienceAnswerWhenCalculatedIsNaN() {
        Assert.assertFalse(
            ScienceService.isCorrectAnswer(Double.NaN, "50")
        );
    }
}