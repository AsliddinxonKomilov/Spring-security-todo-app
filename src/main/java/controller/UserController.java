package controller;

import entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import repository.UserRepository;
import utility.Roles;

import java.time.LocalDateTime;

@Controller
public class UserController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/register")
    public String register() {
        return "frontend/register";
    }

    @GetMapping("/login")
    public String login() {
        return "frontend/login";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam("login") String login, @RequestParam("password") String password) {
        if (userRepository.findByLogin(login) != null) {
            return "redirect:/register?error=true";
        }

        try {
            User user = User.builder()
                    .login(login)
                    .password(passwordEncoder.encode(password))
                    .created_at(LocalDateTime.now())
                    .role(Roles.USER)
                    .build();

            userRepository.save(user);
            return "redirect:/login";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/register?error=true";
        }
    }
    @GetMapping("/admin")
    public String adminPage() {
        return "redirect:/todos";
    }

    @GetMapping("/user")
    public String userPage() {
        return "redirect:/todos";
    }
}
