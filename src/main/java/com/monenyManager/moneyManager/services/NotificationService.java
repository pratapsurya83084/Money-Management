package com.monenyManager.moneyManager.services;


import com.monenyManager.moneyManager.dtos.ExpenseDto;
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

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class    NotificationService {

    private  final ProfileRepository profileRepository;
    private final EmailService emailService;
    private final ExpenseService expenseService;

//    @Value("${front_end_url}")
    private   String frontendUrl = "http://localhost:5173";

    @Scheduled(cron = "0 0 22 * * *",zone = "IST")  // Every 10 pm daily run
//    @Scheduled(cron = "0 * * * * *",zone = "IST")   // every minutes
    public  void SendDailyNotificationExpenseReminder(){
     log.info("job started : SendDailyNotificationExpenseReminder()");

        List<ProfileEntity> profiles = profileRepository.findAll();

        for(ProfileEntity profile : profiles){
            String body = "Hi " +profile.getFullName() + "\n"
                       +"This is your daily reminder from Money Manager!" +"\n"
                       +"Don't forget to update your daily income and expenses in the Money Manager application."+"\n"
                       +"Take a moment to record today's transactions and stay on top of your finances!"+"\n"
                       + "<br><br>"
                       + "<a href='" + frontendUrl + "' "
                       + "style='display:inline-block; padding:12px 24px; "
                       + "background-color:#2563eb; color:white; "
                       + "text-decoration:none; border-radius:6px; "
                       + "font-weight:bold;'>"
                       + "Open Money Manager"
                       + "</a>"
                       + "<br><br>"
                       +"Thank you for using Money Manager."+"\n"
                       +"Thanks & Regards,"+"\n"
                       +"Money Manager Team";


            //call here sendmail Service
            emailService.SendMail(profile.getEmail() , "Add Your Today's Income & Expenses – Money Manager",body);
        }
        log.info("job Finished : SendDailyNotificationExpenseReminder()");
    }


    //send daily Expense summary notification
   @Scheduled(cron = "0 0 21 * * *",zone = "IST") // every 10 pm send automatically

    // @Scheduled(cron = "0 * * * * *", zone = "Asia/Kolkata") //evry minutes send
    public void SendDailyExpenseSummary() {

        log.info("Job started: SendDailyExpenseSummary()");

        List<ProfileEntity> profiles = profileRepository.findAll();

        for (ProfileEntity profile : profiles) {

            log.info("User ID: {}", profile.getId());
            log.info("User Email: {}", profile.getEmail());
            log.info("Today's Date: {}", LocalDate.now());
//            log.info("Total Expenses: {}", todaysExpenses.size());

            List<ExpenseDto> todaysExpenses =
                    expenseService.findExpenseByProfielIdandDate(
                            profile.getId(), LocalDate.now()
                    );

            StringBuilder table = new StringBuilder();

            table.append("<table style='border-collapse:collapse;width:100%;'>");

            // Table Header
            table.append("<tr style='background-color:#2563eb;color:white;'>")
                    .append("<th style='padding:10px;border:1px solid #ddd;'>Sr.No</th>")
                    .append("<th style='padding:10px;border:1px solid #ddd;'>Name</th>")
                    .append("<th style='padding:10px;border:1px solid #ddd;'>Amount</th>")
                    .append("<th style='padding:10px;border:1px solid #ddd;'>Category</th>")
                    .append("<th style='padding:10px;border:1px solid #ddd;'>Date</th>")
                    .append("</tr>");

            int i = 1;

            for (ExpenseDto expense : todaysExpenses) {

                log.info("Expense: {}, Amount: {}, Category: {}",
                        expense.getName(),
                        expense.getAmount(),
                        expense.getCategoryName());


                table.append("<tr>")
                        .append("<td style='border:1px solid #ddd;padding:8px;'>")
                        .append(i++).append("</td>")

                        .append("<td style='border:1px solid #ddd;padding:8px;'>")
                        .append(expense.getName()).append("</td>")

                        .append("<td style='border:1px solid #ddd;padding:8px;'>")
                        .append(expense.getAmount()).append("</td>")

                        .append("<td style='border:1px solid #ddd;padding:8px;'>")
                        .append(expense.getCategoryName()).append("</td>")

                        .append("<td style='border:1px solid #ddd;padding:8px;'>")
                        .append(expense.getCreatedAt()).append("</td>")

                        .append("</tr>");
            }

            table.append("</table>");

            String body =
                    "<html><body>" +
                            "<h3>Hi " + profile.getFullName() + ",</h3>" +
                            "<p>Here is a summary of your expenses today:</p>" +
                            table +
                            "<br><br>" +
                            "<p>Best Regards,<br>" +
                            "<b>Money Manager Team</b></p>" +
                            "</body></html>";

            emailService.SendMail(
                    profile.getEmail(),
                    "Your Daily Expense Summary",
                    body
            );
        }
    }

}
