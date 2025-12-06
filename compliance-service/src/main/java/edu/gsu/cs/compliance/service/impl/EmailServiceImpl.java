package edu.gsu.cs.compliance.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import edu.gsu.cs.compliance.dto.InviteRequestDto;
import edu.gsu.cs.compliance.service.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired private JavaMailSender javaMailSender;

    @Value("${spring.mail.username}") private String sender;

    private String subject = "Invitation to Entity Compliance Management System";
    private String msg = "Please use this link to complete your ECMS account to gain login access.";
    private String link = "http://localhost:3000/register?invite=1a2b3c";
    private String linkLabel = "Click to Register";


    public String sendInviteEmail(InviteRequestDto dto, String registerUrl)
    {
        try {

            // Creating a simple mail message
            SimpleMailMessage mailMessage
                = new SimpleMailMessage();

            // Setting up necessary details
            mailMessage.setFrom(sender);
            mailMessage.setTo(dto.getEmail());
            mailMessage.setText("Hello " + dto.getFirstName() + " " + dto.getLastName() + ",\n" + msg + "\n" + registerUrl);
            mailMessage.setSubject(subject);

            // Sending the mail
            javaMailSender.send(mailMessage);
            return "Mail Sent Successfully...";
        }

        // Catch block to handle the exceptions
        catch (Exception e) {
            return "Error while Sending Mail";
        }
    }
    
    
    public String
    sendMimeMail(String email)
    {
        // Creating a mime message
        MimeMessage mimeMessage
            = javaMailSender.createMimeMessage();
        MimeMessageHelper mimeMessageHelper;

        String htmlContent = "<h2>ECMS Invite</h2> <p>" + msg + "<a href="+ link + ">" + linkLabel + "</a></p>";

        try {

            // Setting multipart as true for attachments to
            // be send
            mimeMessageHelper
                = new MimeMessageHelper(mimeMessage, true);
            mimeMessageHelper.setFrom(sender);
            mimeMessageHelper.setTo(email);
            mimeMessageHelper.setText(htmlContent, true);
            mimeMessageHelper.setSubject(
                subject);

            // Adding the attachment
           /*  FileSystemResource file
                = new FileSystemResource(
                    new File(details.getAttachment()));

            mimeMessageHelper.addAttachment(
                file.getFilename(), file); */

            // Sending the mail
            javaMailSender.send(mimeMessage);
            return "Mail sent Successfully";
        }

        // Catch block to handle MessagingException
        catch (MessagingException e) {

            // Display message when exception occurred
            return "Error while sending mail!!!";
        }
    }
}