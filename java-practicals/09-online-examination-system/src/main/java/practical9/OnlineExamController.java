package practical9;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class OnlineExamController {

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        HttpServletResponse response) {

        if ("student".equals(username) && "1234".equals(password)) {
            session.setAttribute("user", username);
            session.setAttribute("score", 0);

            Cookie userCookie = new Cookie("studentUser", username);
            userCookie.setMaxAge(60 * 60);
            userCookie.setPath("/");
            response.addCookie(userCookie);

            return "redirect:/exam";
        }

        return "redirect:/login.html?error=invalid";
    }

    @GetMapping("/exam")
    public String showExam(HttpSession session) {
        String user = (String) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login.html";
        }
        return "exam";
    }

    @PostMapping("/exam")
    public String submitExam(@RequestParam(required = false) String q1,
                             @RequestParam(required = false) String q2,
                             @RequestParam(required = false) String q3,
                             @RequestParam(required = false) String q4,
                             @RequestParam(required = false) String q5,
                             HttpSession session,
                             HttpServletResponse response) {

        int score = 0;
        if ("language".equals(q1)) {
            score++;
        }
        if ("markup".equals(q2)) {
            score++;
        }
        if ("css".equals(q3)) {
            score++;
        }
        if ("http".equals(q4)) {
            score++;
        }
        if ("sun".equals(q5)) {
            score++;
        }

        session.setAttribute("score", score);

        Cookie scoreCookie = new Cookie("latestScore", String.valueOf(score));
        scoreCookie.setMaxAge(60 * 60);
        scoreCookie.setPath("/");
        response.addCookie(scoreCookie);

        return "redirect:/result";
    }

    @GetMapping("/result")
    public String result(HttpSession session, HttpServletRequest request, Model model) {
        String user = (String) session.getAttribute("user");
        Integer score = (Integer) session.getAttribute("score");
        String latestScore = "";

        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("latestScore".equals(cookie.getName())) {
                    latestScore = cookie.getValue();
                    break;
                }
            }
        }

        model.addAttribute("user", user == null ? "Guest" : user);
        model.addAttribute("score", score == null ? 0 : score);
        model.addAttribute("latestScore", latestScore);
        return "result";
    }
}
