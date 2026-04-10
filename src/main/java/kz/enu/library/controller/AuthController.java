package kz.enu.library.controller;

import kz.enu.library.model.User;
import kz.enu.library.repository.UserRepository;
import kz.enu.library.service.EmailService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final EmailService emailService; // ЛАБ 10: добавили

    public AuthController(UserRepository repo,
                          PasswordEncoder encoder,
                          EmailService emailService) {
        this.repo = repo;
        this.encoder = encoder;
        this.emailService = emailService;
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        user.setRole("USER");
        repo.save(user);

        try {
            emailService.sendEmail(
                    user.getEmail(),
                    "Регистрация прошла успешно",
                    "Здравствуйте, " + user.getUsername() + "!\n\n" +
                            "Вы успешно зарегистрировались в Library System.\n" +
                            "Можете войти по адресу: http://localhost:8080/login"
            );
        } catch (Exception e) {
            System.out.println("Ошибка отправки email: " + e.getMessage());
        }

        return "redirect:/login";
    }
}