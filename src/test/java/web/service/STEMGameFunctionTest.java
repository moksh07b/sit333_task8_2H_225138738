package web.service;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class STEMGameFunctionTest {

	WebDriver driver;

	private void sleep(long sec) {
		try {
			Thread.sleep(sec * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Before
	public void setup() {
		
		driver = new ChromeDriver();
		driver.navigate().to("http://localhost:8080/login");
		sleep(1);
	}

	@After
	public void tearDown() {
		if (driver != null) {
			driver.close();
		}
	}

	private void login() {
		driver.findElement(By.id("username")).sendKeys("ahsan");
		driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
		driver.findElement(By.id("dob")).sendKeys("2000-01-01");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		sleep(1);
	}

	private void answerQuestion(String number1, String number2, String result) {
		driver.findElement(By.id("number1")).sendKeys(number1);
		driver.findElement(By.id("number2")).sendKeys(number2);
		driver.findElement(By.id("result")).sendKeys(result);
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		sleep(1);
	}

	private void goToQ2() {
		login();
		answerQuestion("2", "3", "5");
	}

	private void goToQ3() {
		goToQ2();
		answerQuestion("10", "5", "5");
	}

	@Test
	public void testLoginSuccess() {
		login();
		Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));
	}

	@Test
	public void testLoginFailure() {
		driver.findElement(By.id("username")).sendKeys("wrong");
		driver.findElement(By.id("passwd")).sendKeys("wrong");
		driver.findElement(By.id("dob")).sendKeys("2000-01-01");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		sleep(1);

		Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
		Assert.assertTrue(driver.getPageSource().contains("Incorrect credentials"));
	}

	@Test
	public void testLoginEmptyFields() {
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		sleep(1);

		Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
	}

	@Test
	public void testLoginOnlyUsername() {
		driver.findElement(By.id("username")).sendKeys("ahsan");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		sleep(1);

		Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
	}

	@Test
	public void testLoginOnlyPassword() {
		driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
		driver.findElement(By.cssSelector("input[type='submit']")).click();

		sleep(1);

		Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
	}

	@Test
	public void testQ1CorrectAnswer() {
		login();
		answerQuestion("2", "3", "5");

		Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));
	}

	@Test
	public void testQ1WrongAnswer() {
		login();
		answerQuestion("2", "3", "10");

		Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));
		Assert.assertTrue(driver.getPageSource().contains("Wrong answer"));
	}

	@Test
	public void testQ1EmptyInput() {
		login();
		answerQuestion("", "", "");

		Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));
		Assert.assertTrue(driver.getPageSource().contains("Wrong answer"));
	}

	@Test
	public void testQ1InvalidTextInput() {
		login();
		answerQuestion("abc", "xyz", "5");

		Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));
		Assert.assertTrue(driver.getPageSource().contains("Wrong answer"));
	}

	@Test
	public void testQ1DecimalNumbers() {
		login();
		answerQuestion("2.5", "3.5", "6");

		Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));
	}

	@Test
	public void testQ2CorrectAnswer() {
		goToQ2();
		answerQuestion("10", "5", "5");

		Assert.assertTrue(driver.getCurrentUrl().contains("/q3"));
	}

	@Test
	public void testQ2WrongAnswer() {
		goToQ2();
		answerQuestion("10", "5", "20");

		Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));
		Assert.assertTrue(driver.getPageSource().contains("Wrong answer"));
	}

	@Test
	public void testQ2EmptyInput() {
		goToQ2();
		answerQuestion("", "", "");

		Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));
		Assert.assertTrue(driver.getPageSource().contains("Wrong answer"));
	}

	@Test
	public void testQ2InvalidTextInput() {
		goToQ2();
		answerQuestion("abc", "xyz", "5");

		Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));
		Assert.assertTrue(driver.getPageSource().contains("Wrong answer"));
	}

	@Test
	public void testQ2NegativeAnswer() {
		goToQ2();
		answerQuestion("5", "10", "-5");

		Assert.assertTrue(driver.getCurrentUrl().contains("/q3"));
	}

	@Test
	public void testQ3CorrectAnswer() {
		goToQ3();
		answerQuestion("4", "5", "20");

		Assert.assertTrue(driver.getCurrentUrl().equals("http://localhost:8080/"));
	}

	@Test
	public void testQ3WrongAnswer() {
		goToQ3();
		answerQuestion("4", "5", "10");

		Assert.assertTrue(driver.getCurrentUrl().contains("/q3"));
		Assert.assertTrue(driver.getPageSource().contains("Wrong answer"));
	}

	@Test
	public void testQ3EmptyInput() {
		goToQ3();
		answerQuestion("", "", "");

		Assert.assertTrue(driver.getCurrentUrl().contains("/q3"));
		Assert.assertTrue(driver.getPageSource().contains("Wrong answer"));
	}

	@Test
	public void testQ3InvalidTextInput() {
		goToQ3();
		answerQuestion("abc", "xyz", "20");

		Assert.assertTrue(driver.getCurrentUrl().contains("/q3"));
		Assert.assertTrue(driver.getPageSource().contains("Wrong answer"));
	}

	@Test
	public void testQ3ZeroMultiplication() {
		goToQ3();
		answerQuestion("7", "0", "0");

		Assert.assertTrue(driver.getCurrentUrl().equals("http://localhost:8080/"));
	}

	@Test
	public void testFullGameFlow() {
		login();
		Assert.assertTrue(driver.getCurrentUrl().contains("/q1"));

		answerQuestion("2", "3", "5");
		Assert.assertTrue(driver.getCurrentUrl().contains("/q2"));

		answerQuestion("10", "5", "5");
		Assert.assertTrue(driver.getCurrentUrl().contains("/q3"));

		answerQuestion("4", "5", "20");
		Assert.assertTrue(driver.getCurrentUrl().equals("http://localhost:8080/"));
	}

	@Test
	public void testURLRoutingLoginPage() {
		driver.navigate().to("http://localhost:8080/login");
		sleep(1);

		Assert.assertTrue(driver.getPageSource().contains("Login"));
	}

	@Test
	public void testURLRoutingQ1Page() {
		driver.navigate().to("http://localhost:8080/q1");
		sleep(1);

		Assert.assertTrue(driver.getPageSource().contains("Q1"));
	}

	@Test
	public void testURLRoutingQ2Page() {
		driver.navigate().to("http://localhost:8080/q2");
		sleep(1);

		Assert.assertTrue(driver.getPageSource().contains("Q2"));
	}

	@Test
	public void testURLRoutingQ3Page() {
		driver.navigate().to("http://localhost:8080/q3");
		sleep(1);

		Assert.assertTrue(driver.getPageSource().contains("Q3"));
	}
}