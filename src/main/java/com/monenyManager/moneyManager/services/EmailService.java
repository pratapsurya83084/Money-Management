package com.monenyManager.moneyManager.services;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
//import lombok.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

private  final JavaMailSender mailSender;

//@Value("${BREVO_MAIL_FROM}")
private  String fromMail="pratapsuryawanshi007@gmail.com";

public void SendMail(String to , String subject , String body){
//    System.out.println("from mail :" + fromMail);
//  try{
////      System.out.println("mailsend sended......");
//      SimpleMailMessage message = new SimpleMailMessage();
//
//      message.setFrom(fromMail);
//      message.setSubject(subject);
//      message.setTo(to);
//      message.setText(body);
//      mailSender.send(message);
////      System.out.print("mailsend : "+ message);
//
//  } catch (Exception e){
//         throw new RuntimeException(e.getMessage());
//  }

    try {
        MimeMessage message = mailSender.createMimeMessage();

        MimeMessageHelper helper =
                new MimeMessageHelper(message, true, "UTF-8");

        helper.setTo(to);
        helper.setSubject(subject);

        // true means HTML content
        helper.setText(body, true);

        mailSender.send(message);

    } catch (Exception e) {
        log.error("Error sending email: {}", e.getMessage());
    }

   }
}
