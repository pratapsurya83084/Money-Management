package com.monenyManager.moneyManager.services;

import lombok.RequiredArgsConstructor;
//import lombok.Value;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

private  final JavaMailSender mailSender;

//@Value("${BREVO_MAIL_FROM}")
private  String fromMail="pratapsuryawanshi007@gmail.com";

public void SendMail(String to , String subject , String body){
//    System.out.println("from mail :" + fromMail);
  try{
//      System.out.println("mailsend sended......");
      SimpleMailMessage message = new SimpleMailMessage();

      message.setFrom(fromMail);
      message.setSubject(subject);
      message.setTo(to);
      message.setText(body);
      mailSender.send(message);
//      System.out.print("mailsend : "+ message);

  } catch (Exception e){
         throw new RuntimeException(e.getMessage());
  }

   }
}
