package edu.gsu.cs.compliance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.gsu.cs.compliance.service.EmailService;

@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins="*")
public class TestController {
    @Autowired
    EmailService emailService;

    @GetMapping("")
    public String getMsg() {
        return "Hello World!";
    }

    // @GetMapping("/mail")
    // public String sendMail(@RequestParam String email)
    // {
    //     String status
    //         = emailService.send(email);

    //     return status;
    // }

    @GetMapping("/test/mail-mime")
    public String sendMimeMail(@RequestParam String email)
    {
        String status
            = emailService.sendMimeMail(email);

        return status;
    }
}

