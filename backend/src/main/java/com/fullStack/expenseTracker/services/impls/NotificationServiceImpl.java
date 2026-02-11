
package com.fullStack.expenseTracker.services.impls;

import com.fullStack.expenseTracker.models.User;
import com.fullStack.expenseTracker.services.NotificationService;
import jakarta.mail.MessagingException;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Override
    public void sendUserRegistrationVerificationEmail(User user)
            throws MessagingException, UnsupportedEncodingException {

        System.out.println("DEV MODE — Email skipped: " + user.getEmail());
    }

    @Override
    public void sendForgotPasswordVerificationEmail(User user)
            throws MessagingException, UnsupportedEncodingException {

        System.out.println("DEV MODE — Forgot password email skipped: " + user.getEmail());
    }
}
