package web.handler;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;

import web.service.LoginService;
import web.service.MathQuestionService;
import web.service.DateUtilityService;
import web.service.ScienceService;

@Controller
@RequestMapping("/")
public class RoutingServlet {

	private static final int TOTAL_QUESTIONS = 6;
	private static final int MAX_ATTEMPTS = 3;

	private int getScore(HttpSession session) {
		Integer score = (Integer) session.getAttribute("score");
		return score == null ? 0 : score;
	}

	private void increaseScore(HttpSession session) {
		int score = getScore(session);
		session.setAttribute("score", score + 1);
	}

	private int getAttempts(HttpSession session, String questionKey) {
		Integer attempts = (Integer) session.getAttribute(questionKey);
		return attempts == null ? 0 : attempts;
	}

	private void increaseAttempts(HttpSession session, String questionKey) {
		int attempts = getAttempts(session, questionKey);
		session.setAttribute(questionKey, attempts + 1);
	}

	private int attemptsRemaining(HttpSession session, String questionKey) {
		return MAX_ATTEMPTS - getAttempts(session, questionKey);
	}

	private void resetGame(HttpSession session) {
		session.setAttribute("score", 0);
		session.setAttribute("q1Attempts", 0);
		session.setAttribute("q2Attempts", 0);
		session.setAttribute("q3Attempts", 0);
		session.setAttribute("date1Attempts", 0);
		session.setAttribute("date2Attempts", 0);
		session.setAttribute("scienceAttempts", 0);
	}

	private String getPerformance(int score) {
		if (score == 6) {
			return "Excellent";
		} else if (score >= 4) {
			return "Good";
		} else if (score >= 2) {
			return "Needs Improvement";
		} else {
			return "Poor";
		}
	}

	@GetMapping("/")
	public String welcome() {
		return "view-welcome";
	}

	@GetMapping("/login")
	public String loginView() {
		return "view-login";
	}

	@PostMapping("/login")
	public RedirectView login(HttpServletRequest request, RedirectAttributes redirectAttributes) {

		String username = request.getParameter("username");
		String password = request.getParameter("passwd");
		String dob = request.getParameter("dob");

		if (LoginService.login(username, password, dob)) {
			HttpSession session = request.getSession();
			resetGame(session);
			return new RedirectView("/q1", true);
		}

		redirectAttributes.addFlashAttribute("message", "Incorrect credentials.");
		return new RedirectView("/login", true);
	}

	@GetMapping("/q1")
	public String q1View(HttpServletRequest request) {
		request.setAttribute("score", getScore(request.getSession()));
		request.setAttribute("attemptsRemaining", attemptsRemaining(request.getSession(), "q1Attempts"));
		return "view-q1";
	}

	@PostMapping("/q1")
	public RedirectView q1(HttpServletRequest request, RedirectAttributes redirectAttributes) {

		HttpSession session = request.getSession();

		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		double calculatedResult = MathQuestionService.q1Addition(number1, number2);

		if (MathQuestionService.isCorrectAnswer(calculatedResult, resultUser)) {
			increaseScore(session);
			return new RedirectView("/q2", true);
		}

		increaseAttempts(session, "q1Attempts");

		if (getAttempts(session, "q1Attempts") >= MAX_ATTEMPTS) {
			return new RedirectView("/q2", true);
		}

		redirectAttributes.addFlashAttribute(
			"message",
			"Wrong answer. Attempts remaining: " + attemptsRemaining(session, "q1Attempts")
		);

		return new RedirectView("/q1", true);
	}

	@GetMapping("/q2")
	public String q2View(HttpServletRequest request) {
		request.setAttribute("score", getScore(request.getSession()));
		request.setAttribute("attemptsRemaining", attemptsRemaining(request.getSession(), "q2Attempts"));
		return "view-q2";
	}

	@PostMapping("/q2")
	public RedirectView q2(HttpServletRequest request, RedirectAttributes redirectAttributes) {

		HttpSession session = request.getSession();

		String number1 = request.getParameter("number1");
		String number2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		double calculatedResult = MathQuestionService.q2Subtraction(number1, number2);

		if (MathQuestionService.isCorrectAnswer(calculatedResult, resultUser)) {
			increaseScore(session);
			return new RedirectView("/q3", true);
		}

		increaseAttempts(session, "q2Attempts");

		if (getAttempts(session, "q2Attempts") >= MAX_ATTEMPTS) {
			return new RedirectView("/q3", true);
		}

		redirectAttributes.addFlashAttribute(
			"message",
			"Wrong answer. Attempts remaining: " + attemptsRemaining(session, "q2Attempts")
		);

		return new RedirectView("/q2", true);
	}

	@GetMapping("/q3")
	public String q3View(HttpServletRequest request) {
		request.setAttribute("score", getScore(request.getSession()));
		request.setAttribute("attemptsRemaining", attemptsRemaining(request.getSession(), "q3Attempts"));
		return "view-q3";
	}

	@PostMapping("/q3")
	public RedirectView q3(HttpServletRequest request, RedirectAttributes redirectAttributes) {

		HttpSession session = request.getSession();

		String num1 = request.getParameter("number1");
		String num2 = request.getParameter("number2");
		String resultUser = request.getParameter("result");

		double calculatedResult = MathQuestionService.q3Multiplication(num1, num2);

		if (MathQuestionService.isCorrectAnswer(calculatedResult, resultUser)) {
			increaseScore(session);
			return new RedirectView("/date1", true);
		}

		increaseAttempts(session, "q3Attempts");

		if (getAttempts(session, "q3Attempts") >= MAX_ATTEMPTS) {
			return new RedirectView("/date1", true);
		}

		redirectAttributes.addFlashAttribute(
			"message",
			"Wrong answer. Attempts remaining: " + attemptsRemaining(session, "q3Attempts")
		);

		return new RedirectView("/q3", true);
	}

	@GetMapping("/date1")
	public String date1View(HttpServletRequest request) {
		request.setAttribute("score", getScore(request.getSession()));
		request.setAttribute("attemptsRemaining", attemptsRemaining(request.getSession(), "date1Attempts"));
		return "view-date1";
	}

	@PostMapping("/date1")
	public RedirectView date1(HttpServletRequest request, RedirectAttributes redirectAttributes) {

		HttpSession session = request.getSession();

		String date = request.getParameter("date");
		String userAnswer = request.getParameter("result");

		String correctAnswer = DateUtilityService.assignmentResubmissionDeadline(date);

		if (DateUtilityService.isCorrectAnswer(correctAnswer, userAnswer)) {
			increaseScore(session);
			return new RedirectView("/date2", true);
		}

		increaseAttempts(session, "date1Attempts");

		if (getAttempts(session, "date1Attempts") >= MAX_ATTEMPTS) {
			return new RedirectView("/date2", true);
		}

		redirectAttributes.addFlashAttribute(
			"message",
			"Incorrect answer. Add 14 days to the submission date. Attempts remaining: "
			+ attemptsRemaining(session, "date1Attempts")
		);

		return new RedirectView("/date1", true);
	}

	@GetMapping("/date2")
	public String date2View(HttpServletRequest request) {
		request.setAttribute("score", getScore(request.getSession()));
		request.setAttribute("attemptsRemaining", attemptsRemaining(request.getSession(), "date2Attempts"));
		return "view-date2";
	}

	@PostMapping("/date2")
	public RedirectView date2(HttpServletRequest request, RedirectAttributes redirectAttributes) {

		HttpSession session = request.getSession();

		String date = request.getParameter("date");
		String userAnswer = request.getParameter("result");

		String correctAnswer = DateUtilityService.warrantyPurchaseDate(date);

		if (DateUtilityService.isCorrectAnswer(correctAnswer, userAnswer)) {
			increaseScore(session);
			return new RedirectView("/science", true);
		}

		increaseAttempts(session, "date2Attempts");

		if (getAttempts(session, "date2Attempts") >= MAX_ATTEMPTS) {
			return new RedirectView("/science", true);
		}

		redirectAttributes.addFlashAttribute(
			"message",
			"Incorrect answer. Subtract 365 days from the warranty expiry date. Attempts remaining: "
			+ attemptsRemaining(session, "date2Attempts")
		);

		return new RedirectView("/date2", true);
	}

	@GetMapping("/science")
	public String scienceView(HttpServletRequest request) {
		request.setAttribute("score", getScore(request.getSession()));
		request.setAttribute("attemptsRemaining", attemptsRemaining(request.getSession(), "scienceAttempts"));
		return "view-science";
	}

	@PostMapping("/science")
	public RedirectView science(HttpServletRequest request, RedirectAttributes redirectAttributes) {

		HttpSession session = request.getSession();

		String mass = request.getParameter("mass");
		String acceleration = request.getParameter("acceleration");
		String userAnswer = request.getParameter("result");

		double correctAnswer = ScienceService.calculateForce(mass, acceleration);

		if (ScienceService.isCorrectAnswer(correctAnswer, userAnswer)) {
			increaseScore(session);
			int finalScore = getScore(session);

			redirectAttributes.addFlashAttribute("completed", true);
			redirectAttributes.addFlashAttribute("finalScore", finalScore);
			redirectAttributes.addFlashAttribute("totalQuestions", TOTAL_QUESTIONS);
			redirectAttributes.addFlashAttribute("performance", getPerformance(finalScore));

			return new RedirectView("/", true);
		}

		increaseAttempts(session, "scienceAttempts");

		if (getAttempts(session, "scienceAttempts") >= MAX_ATTEMPTS) {
			int finalScore = getScore(session);

			redirectAttributes.addFlashAttribute("completed", true);
			redirectAttributes.addFlashAttribute("finalScore", finalScore);
			redirectAttributes.addFlashAttribute("totalQuestions", TOTAL_QUESTIONS);
			redirectAttributes.addFlashAttribute("performance", getPerformance(finalScore));

			return new RedirectView("/", true);
		}

		redirectAttributes.addFlashAttribute(
			"message",
			"Incorrect answer. Force = Mass x Acceleration. Attempts remaining: "
			+ attemptsRemaining(session, "scienceAttempts")
		);

		return new RedirectView("/science", true);
	}
}