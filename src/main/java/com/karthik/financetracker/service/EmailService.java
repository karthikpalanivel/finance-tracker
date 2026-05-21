package com.karthik.financetracker.service;

import com.karthik.financetracker.model.Expense;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendExpenseReport(String toEmail,
                                  List<Expense> expenses) {

        StringBuilder body = new StringBuilder();

        body.append("Finance Tracker Expense Report\n\n");
        body.append("--------------------------------\n\n");

        double total = 0;

        for (Expense e : expenses) {

            body.append(
                    e.getTitle()
                            + " - ₹"
                            + e.getAmount()
                            + " - "
                            + e.getCategory()
                            + "\n"
            );

            total += e.getAmount();
        }

        body.append("\n--------------------------------\n");
        body.append("Total Expense: ₹" + total);

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(toEmail);

        message.setSubject(
                "Finance Tracker Expense Report"
        );

        message.setText(body.toString());

        mailSender.send(message);
    }
}