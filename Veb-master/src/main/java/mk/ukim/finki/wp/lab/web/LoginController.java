package mk.ukim.finki.wp.lab.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController<String> {

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
