package back.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/captcha")
public class CaptchaController {

    @GetMapping("/generate")
    public String generateCaptcha(HttpSession session) {
        String captcha = String.valueOf((int)(Math.random() * 9000) + 1000);
        session.setAttribute("captcha", captcha);
        return captcha;
    }

    @PostMapping("/verify")
    public String verifyCaptcha(@RequestParam String userInput, HttpSession session) {
        String captcha = (String) session.getAttribute("captcha");
        if (captcha != null && captcha.equals(userInput)) {
            session.removeAttribute("captcha"); // one-time use
            return "Captcha correct";
        }
        return "Captcha wrong";
    }
}
