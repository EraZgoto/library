package kz.enu.library.controller;

import kz.enu.library.service.EmailService;
import org.springframework.web.bind.annotation.*;

// ЛАБ 10: контроллер для тестовой отправки email
@RestController
@RequestMapping("/email")
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/send")
    public String send() {
        emailService.sendEmail(
                "travelling90lvl@gmail.com",
                "Тест",
                "Тестовое сообщение из Library System!"
        );
        return "Email отправлен!";
    }
}