package web.service;

import org.junit.After; 
import java.time.Duration;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class STEMGameFunctionTest {

    WebDriver driver;
    private final String BASE_URL = "http://localhost:8080";

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.manage().deleteAllCookies();
            driver.quit();
        }
    }

    private void login() {
        driver.navigate().to(BASE_URL + "/login");

        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys("ahsan");

        driver.findElement(By.id("passwd")).clear();
        driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");

        driver.findElement(By.id("dob")).clear();
        driver.findElement(By.id("dob")).sendKeys("2000-01-01");

        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    private void answerMathQuestion(String number1, String number2, String result) {
        driver.findElement(By.id("number1")).clear();
        driver.findElement(By.id("number1")).sendKeys(number1);

        driver.findElement(By.id("number2")).clear();
        driver.findElement(By.id("number2")).sendKeys(number2);

        driver.findElement(By.id("result")).clear();
        driver.findElement(By.id("result")).sendKeys(result);

        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    private void answerDateQuestion(String date, String result) {
        driver.findElement(By.id("date")).clear();
        driver.findElement(By.id("date")).sendKeys(date);

        driver.findElement(By.id("result")).clear();
        driver.findElement(By.id("result")).sendKeys(result);

        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    private void answerScienceQuestion(String mass, String acceleration, String result) {
        driver.findElement(By.id("mass")).clear();
        driver.findElement(By.id("mass")).sendKeys(mass);

        driver.findElement(By.id("acceleration")).clear();
        driver.findElement(By.id("acceleration")).sendKeys(acceleration);

        driver.findElement(By.id("result")).clear();
        driver.findElement(By.id("result")).sendKeys(result);

        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    private void completeMathQuestions() {
        answerMathQuestion("10", "5", "15");
        answerMathQuestion("10", "5", "5");
        answerMathQuestion("10", "5", "50");
    }

    private void completeDateQuestions() {
        answerDateQuestion("05152026", "2026-05-29");
        answerDateQuestion("12312026", "2025-12-31");
    }

    private void reachDate1() {
        login();
        completeMathQuestions();
    }

    private void reachScience() {
        login();
        completeMathQuestions();
        completeDateQuestions();
    }

    // 1
    @Test
    public void testFullGameCompletionAllCorrect() {
        reachScience();

        answerScienceQuestion("10", "5", "50");

        Assert.assertTrue(driver.getPageSource().contains("STEM Game Completed"));
        Assert.assertTrue(driver.getPageSource().contains("Final Score: 6 / 6"));
        Assert.assertTrue(driver.getPageSource().contains("Performance: Excellent"));
    }

    // 2
    @Test
    public void testInvalidLoginStaysOnLoginPage() {
        driver.navigate().to(BASE_URL + "/login");

        driver.findElement(By.id("username")).sendKeys("wrong");
        driver.findElement(By.id("passwd")).sendKeys("wrong");
        driver.findElement(By.id("dob")).sendKeys("2000-01-01");

        driver.findElement(By.cssSelector("input[type='submit']")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
        Assert.assertTrue(driver.getPageSource().contains("Incorrect credentials"));
    }

    // 3
    @Test
    public void testEmptyLoginRejected() {
        driver.navigate().to(BASE_URL + "/login");

        driver.findElement(By.id("username")).sendKeys("");
        driver.findElement(By.id("passwd")).sendKeys("");
        driver.findElement(By.id("dob")).sendKeys("");

        driver.findElement(By.cssSelector("input[type='submit']")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    // 4
    @Test
    public void testQ1CorrectMovesToQ2() {
        login();

        answerMathQuestion("10", "5", "15");

        Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));
    }

    // 5
    @Test
    public void testQ1WrongThenCorrect() {
        login();

        answerMathQuestion("10", "5", "100");

        Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));
        Assert.assertTrue(driver.getPageSource().contains("Attempts remaining"));

        answerMathQuestion("10", "5", "15");

        Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));
    }

    // 6
    @Test
    public void testQ1ThreeWrongAttemptsMovesToQ2() {
        login();

        answerMathQuestion("10", "5", "100");
        answerMathQuestion("10", "5", "100");
        answerMathQuestion("10", "5", "100");

        Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));
    }

    // 7
    @Test
    public void testQ1EmptyInputRejected() {
        login();

        answerMathQuestion("", "", "");

        Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));
    }

    // 8
    @Test
    public void testQ1BoundaryZeroAddition() {
        login();

        answerMathQuestion("0", "0", "0");

        Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));
    }

    // 9
    @Test
    public void testQ1LargeNumberAddition() {
        login();

        answerMathQuestion("1000", "2000", "3000");

        Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));
    }

    // 10
    @Test
    public void testQ2CorrectMovesToQ3() {
        login();

        answerMathQuestion("10", "5", "15");
        answerMathQuestion("10", "5", "5");

        Assert.assertTrue(driver.getCurrentUrl().contains("/q3"));
    }

    // 11
    @Test
    public void testQ2NegativeResultBoundary() {
        login();

        answerMathQuestion("10", "5", "15");
        answerMathQuestion("5", "10", "-5");

        Assert.assertTrue(driver.getCurrentUrl().contains("/q3"));
    }

    // 12
    @Test
    public void testQ2ThreeWrongAttemptsMovesToQ3() {
        login();

        answerMathQuestion("10", "5", "15");

        answerMathQuestion("10", "5", "100");
        answerMathQuestion("10", "5", "100");
        answerMathQuestion("10", "5", "100");

        Assert.assertTrue(driver.getCurrentUrl().contains("/q3"));
    }

    // 13
    @Test
    public void testQ3CorrectMovesToDate1() {
        login();

        answerMathQuestion("10", "5", "15");
        answerMathQuestion("10", "5", "5");
        answerMathQuestion("10", "5", "50");

        Assert.assertTrue(driver.getCurrentUrl().contains("/date1"));
    }

    // 14
    @Test
    public void testQ3MultiplicationByZeroBoundary() {
        login();

        answerMathQuestion("10", "5", "15");
        answerMathQuestion("10", "5", "5");
        answerMathQuestion("15", "0", "0");

        Assert.assertTrue(driver.getCurrentUrl().contains("/date1"));
    }

    // 15
    @Test
    public void testQ3ThreeWrongAttemptsMovesToDate1() {
        login();

        answerMathQuestion("10", "5", "15");
        answerMathQuestion("10", "5", "5");

        answerMathQuestion("10", "5", "100");
        answerMathQuestion("10", "5", "100");
        answerMathQuestion("10", "5", "100");

        Assert.assertTrue(driver.getCurrentUrl().contains("/date1"));
    }

    // 16
    @Test
    public void testDate1NormalScenario() {
        reachDate1();

        answerDateQuestion("05152026", "2026-05-29");

        Assert.assertTrue(driver.getCurrentUrl().contains("/date2"));
    }

    // 17
    @Test
    public void testDate1MonthBoundary() {
        reachDate1();

        answerDateQuestion("05252026", "2026-06-08");

        Assert.assertTrue(driver.getCurrentUrl().contains("/date2"));
    }

    // 18
    @Test
    public void testDate1LeapYearBoundary() {
        reachDate1();

        answerDateQuestion("02152024", "2024-02-29");

        Assert.assertTrue(driver.getCurrentUrl().contains("/date2"));
    }

    // 19
    @Test
    public void testDate1EndOfYearBoundary() {
        reachDate1();

        answerDateQuestion("12252026", "2027-01-08");

        Assert.assertTrue(driver.getCurrentUrl().contains("/date2"));
    }

    // 20
    @Test
    public void testDate1WrongAnswerShowsFeedback() {
        reachDate1();

        answerDateQuestion("05152026", "2026-05-20");

        Assert.assertTrue(driver.getCurrentUrl().contains("/date1"));
        Assert.assertTrue(driver.getPageSource().contains("Incorrect answer"));
    }

    // 21
    @Test
    public void testDate1ThreeWrongAttemptsMovesToDate2() {
        reachDate1();

        answerDateQuestion("05152026", "wrong");
        answerDateQuestion("05152026", "wrong");
        answerDateQuestion("05152026", "wrong");

        Assert.assertTrue(driver.getCurrentUrl().contains("/date2"));
    }

    // 22
    @Test
    public void testDate2NormalScenario() {
        reachDate1();

        answerDateQuestion("05152026", "2026-05-29");
        answerDateQuestion("12312026", "2025-12-31");

        Assert.assertTrue(driver.getCurrentUrl().contains("/science"));
    }

    // 23
    @Test
    public void testDate2YearBoundary() {
        reachDate1();

        answerDateQuestion("05152026", "2026-05-29");
        answerDateQuestion("01012026", "2025-01-01");

        Assert.assertTrue(driver.getCurrentUrl().contains("/science"));
    }

    // 24
    @Test
    public void testDate2LeapYearBoundary() {
        reachDate1();

        answerDateQuestion("05152026", "2026-05-29");
        answerDateQuestion("02292024", "2023-03-01");

        Assert.assertTrue(driver.getCurrentUrl().contains("/science"));
    }

    // 25
    @Test
    public void testDate2InvalidFormatRejected() {
        reachDate1();

        answerDateQuestion("05152026", "2026-05-29");
        answerDateQuestion("12312026", "31/12/2025");

        Assert.assertTrue(driver.getCurrentUrl().contains("/date2"));
        Assert.assertTrue(driver.getPageSource().contains("Incorrect answer"));
    }

    // 26
    @Test
    public void testDate2ThreeWrongAttemptsMovesToScience() {
        reachDate1();

        answerDateQuestion("05152026", "2026-05-29");

        answerDateQuestion("12312026", "wrong");
        answerDateQuestion("12312026", "wrong");
        answerDateQuestion("12312026", "wrong");

        Assert.assertTrue(driver.getCurrentUrl().contains("/science"));
    }

    // 27
    @Test
    public void testScienceNormalForceCalculation() {
        reachScience();

        answerScienceQuestion("10", "5", "50");

        Assert.assertTrue(driver.getPageSource().contains("STEM Game Completed"));
    }

    // 28
    @Test
    public void testScienceZeroMassBoundary() {
        reachScience();

        answerScienceQuestion("0", "5", "0");

        Assert.assertTrue(driver.getPageSource().contains("STEM Game Completed"));
    }

    // 29
    @Test
    public void testScienceDecimalInput() {
        reachScience();

        answerScienceQuestion("2.5", "4", "10");

        Assert.assertTrue(driver.getPageSource().contains("STEM Game Completed"));
    }

    // 30
    @Test
    public void testScienceLargeNumberCalculation() {
        reachScience();

        answerScienceQuestion("1000", "20", "20000");

        Assert.assertTrue(driver.getPageSource().contains("STEM Game Completed"));
    }

    // 31
    @Test
    public void testScienceNegativeValueRejected() {
        reachScience();

        answerScienceQuestion("-5", "3", "-15");

        Assert.assertTrue(driver.getCurrentUrl().contains("/science"));
        Assert.assertTrue(driver.getPageSource().contains("Incorrect answer"));
    }

    // 32
    @Test
    public void testScienceEmptyFieldsRejected() {
        reachScience();

        answerScienceQuestion("", "", "");

        Assert.assertTrue(driver.getCurrentUrl().contains("/science"));
    }

    // 33
    @Test
    public void testScienceWrongThenCorrect() {
        reachScience();

        answerScienceQuestion("10", "5", "40");

        Assert.assertTrue(driver.getCurrentUrl().contains("/science"));
        Assert.assertTrue(driver.getPageSource().contains("Incorrect answer"));

        answerScienceQuestion("10", "5", "50");

        Assert.assertTrue(driver.getPageSource().contains("STEM Game Completed"));
    }

    // 34
    @Test
    public void testScienceThreeWrongAttemptsCompletesGame() {
        reachScience();

        answerScienceQuestion("10", "5", "wrong");
        answerScienceQuestion("10", "5", "wrong");
        answerScienceQuestion("10", "5", "wrong");

        Assert.assertTrue(driver.getPageSource().contains("STEM Game Completed"));
    }

    // 35
    @Test
    public void testFinalScoreWithOneFailedQuestion() {
        login();

        completeMathQuestions();

        answerDateQuestion("05152026", "2026-05-29");

        answerDateQuestion("12312026", "wrong");
        answerDateQuestion("12312026", "wrong");
        answerDateQuestion("12312026", "wrong");

        answerScienceQuestion("10", "5", "50");

        Assert.assertTrue(driver.getPageSource().contains("STEM Game Completed"));
        Assert.assertTrue(driver.getPageSource().contains("Final Score: 5 / 6"));
        Assert.assertTrue(driver.getPageSource().contains("Performance: Good"));
    }

    // 36
    @Test
    public void testFinalScoreWithMultipleFailedQuestions() {
        login();

        answerMathQuestion("10", "5", "15");

        answerMathQuestion("10", "5", "wrong");
        answerMathQuestion("10", "5", "wrong");
        answerMathQuestion("10", "5", "wrong");

        answerMathQuestion("10", "5", "50");

        answerDateQuestion("05152026", "wrong");
        answerDateQuestion("05152026", "wrong");
        answerDateQuestion("05152026", "wrong");

        answerDateQuestion("12312026", "2025-12-31");

        answerScienceQuestion("10", "5", "50");

        Assert.assertTrue(driver.getPageSource().contains("STEM Game Completed"));
        Assert.assertTrue(driver.getPageSource().contains("Final Score: 4 / 6"));
    }

    // 37
    @Test
    public void testSessionResetOnNewLogin() {
        reachScience();

        answerScienceQuestion("10", "5", "50");

        driver.findElement(By.linkText("Play Again")).click();

        login();

        Assert.assertTrue(driver.getPageSource().contains("Current Score: 0 / 6"));
    }
}