package com.fullStack.expenseTracker.services.impls;

import com.fullStack.expenseTracker.dto.reponses.ApiResponseDto;
import com.fullStack.expenseTracker.dto.requests.ResetPasswordRequestDto;
import com.fullStack.expenseTracker.dto.requests.SignUpRequestDto;
import com.fullStack.expenseTracker.enums.ApiResponseStatus;
import com.fullStack.expenseTracker.exceptions.*;
import com.fullStack.expenseTracker.factories.RoleFactory;
import com.fullStack.expenseTracker.models.Role;
import com.fullStack.expenseTracker.models.User;
import com.fullStack.expenseTracker.repository.UserRepository;
import com.fullStack.expenseTracker.services.AuthService;
import com.fullStack.expenseTracker.services.NotificationService;
import com.fullStack.expenseTracker.services.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final UserRepository userRepository;
    private final NotificationService notificationService;
    private final RoleFactory roleFactory;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.verificationCodeExpirationMs}")
    private long EXPIRY_PERIOD;

    // ================= REGISTER =================

    @Override
    public ResponseEntity<ApiResponseDto<?>> save(SignUpRequestDto dto)
            throws UserAlreadyExistsException {

        if (userService.existsByUsername(dto.getUserName()))
            throw new UserAlreadyExistsException("Username already taken");

        if (userService.existsByEmail(dto.getEmail()))
            throw new UserAlreadyExistsException("Email already taken");

        User user = buildUser(dto);

        userRepository.save(user);

        try {
            notificationService.sendUserRegistrationVerificationEmail(user);
        } catch (Exception e) {
            log.error("Mail send failed", e);
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponseDto<>(
                        ApiResponseStatus.SUCCESS,
                        HttpStatus.CREATED,
                        "Verification email sent"
                ));
    }

    // ================= VERIFY REGISTER =================

    @Override
    public ResponseEntity<ApiResponseDto<?>> verifyRegistrationVerification(String code)
            throws UserVerificationFailedException {

        User user = userRepository.findByVerificationCode(code);

        if (user == null)
            throw new UserVerificationFailedException("Invalid code");

        if (System.currentTimeMillis() >
                user.getVerificationCodeExpiryTime().getTime())
            throw new UserVerificationFailedException("Code expired");

        user.setVerificationCode(null);
        user.setVerificationCodeExpiryTime(null);
        user.setEnabled(true);

        userRepository.save(user);

        return ResponseEntity.ok(
                new ApiResponseDto<>(
                        ApiResponseStatus.SUCCESS,
                        HttpStatus.OK,
                        "Account verified"
                ));
    }

    // ================= RESEND CODE =================

    @Override
    public ResponseEntity<ApiResponseDto<?>> resendVerificationCode(String email)
            throws UserNotFoundException {

        User user = userService.findByEmail(email);

        user.setVerificationCode(generateCode());
        user.setVerificationCodeExpiryTime(expiry());

        userRepository.save(user);

        try {
            notificationService.sendUserRegistrationVerificationEmail(user);
        } catch (Exception e) {
            log.error("Mail error", e);
        }

        return ResponseEntity.ok(
                new ApiResponseDto<>(
                        ApiResponseStatus.SUCCESS,
                        HttpStatus.OK,
                        "Verification resent"
                ));
    }

    // ================= FORGOT PASSWORD =================

    @Override
    public ResponseEntity<ApiResponseDto<?>> verifyForgotPasswordVerification(String code)
            throws UserVerificationFailedException {

        User user = userRepository.findByVerificationCode(code);

        if (user == null)
            throw new UserVerificationFailedException("Invalid code");

        if (System.currentTimeMillis() >
                user.getVerificationCodeExpiryTime().getTime())
            throw new UserVerificationFailedException("Code expired");

        user.setVerificationCode(null);
        user.setVerificationCodeExpiryTime(null);
        userRepository.save(user);

        return ResponseEntity.ok(
                new ApiResponseDto<>(
                        ApiResponseStatus.SUCCESS,
                        HttpStatus.OK,
                        "Code verified"
                ));
    }

    // ================= RESET PASSWORD =================

    @Override
    public ResponseEntity<ApiResponseDto<?>> resetPassword(
            ResetPasswordRequestDto dto)
            throws UserNotFoundException {

        User user = userService.findByEmail(dto.getEmail());

        if (!passwordEncoder.matches(
                dto.getCurrentPassword(),
                user.getPassword()))
            return ResponseEntity.badRequest().body(
                    new ApiResponseDto<>(
                            ApiResponseStatus.FAILED,
                            HttpStatus.BAD_REQUEST,
                            "Wrong current password"
                    ));

        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        userRepository.save(user);

        return ResponseEntity.ok(
                new ApiResponseDto<>(
                        ApiResponseStatus.SUCCESS,
                        HttpStatus.OK,
                        "Password updated"
                ));
    }

    // ================= HELPERS =================

    private User buildUser(SignUpRequestDto dto) {

        User user = new User();

        user.setUsername(dto.getUserName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setVerificationCode(generateCode());
        user.setVerificationCodeExpiryTime(expiry());
        user.setEnabled(false);
        user.setRoles(resolveRoles(dto.getRoles()));

        return user;
    }

    private Set<Role> resolveRoles(Set<String> roles) {

        Set<Role> set = new HashSet<>();

        if (roles == null || roles.isEmpty()) {
            try {
                set.add(roleFactory.getInstance("user"));
            } catch (RoleNotFoundException e) {
                throw new RuntimeException(e);
            }
            return set;
        }

        for (String r : roles) {
            try {
                set.add(roleFactory.getInstance(r));
            } catch (RoleNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        return set;
    }

    private String generateCode() {
        return String.valueOf((int)(Math.random() * 1000000));
    }

    private Date expiry() {
        return new Date(System.currentTimeMillis() + EXPIRY_PERIOD);
    }
    @Override
    public ResponseEntity<ApiResponseDto<?>> verifyEmailAndSendForgotPasswordVerificationEmail(String email)
            throws UserNotFoundException {

        User user = userService.findByEmail(email);

        user.setVerificationCode(generateCode());
        user.setVerificationCodeExpiryTime(expiry());

        userRepository.save(user);

        try {
            notificationService.sendForgotPasswordVerificationEmail(user);
        } catch (Exception e) {
            log.error("Forgot password mail failed", e);
        }

        return ResponseEntity.ok(
                new ApiResponseDto<>(
                        ApiResponseStatus.SUCCESS,
                        HttpStatus.OK,
                        "Forgot password verification email sent"
                ));
    }

}
