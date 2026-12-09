package com.monenyManager.moneyManager.services;


import com.monenyManager.moneyManager.entity.ProfileEntity;
import com.monenyManager.moneyManager.repository.ProfileRepository;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private  final ProfileRepository profileRepository;
    private final EmailService emailService;
    private final ExpenseService expenseService;

//    @Value("${front_end_url}")
    private   String frontendUrl = "http://localhost:5173";

//    @Scheduled(cron = "0 0 22 * * *",zone = "IST")  // Every 10 pm daily run
    @Scheduled(cron = "0 * * * * *",zone = "IST")   // every minutes
    public  void SendDailyNotificationExpenseReminder(){
     log.info("job started : SendDailyNotificationExpenseReminder()");

        List<ProfileEntity> profiles = profileRepository.findAll();

        for(ProfileEntity profile : profiles){
            String body = "Hi " +profile.getFullName() + "\n"
                       +"This is your daily reminder from Money Manager!" +"\n"
                       +"Don't forget to update your daily income and expenses in the Money Manager application."+"\n"
                       +"Take a moment to record today's transactions and stay on top of your finances!"+"\n\n"
                       +"Thank you for using Money Manager."+"\n\n"
                       +"Thanks & Regards,"+"\n"
                       +"Money Manager Team"
                    ;


            //call here sendmail Service
            emailService.SendMail(profile.getEmail() , "Add Your Today's Income & Expenses – Money Manager",body);
        }
    }

}
