package com.fullStack.expenseTracker.services;

import com.fullStack.expenseTracker.dto.reponses.ApiResponseDto;
import com.fullStack.expenseTracker.dto.requests.ResetPasswordRequestDto;
import com.fullStack.expenseTracker.dto.requests.SignUpRequestDto;
import com.fullStack.expenseTracker.exceptions.*;

import org.springframework.http.ResponseEntity;

public interface AuthService {

    ResponseEntity<ApiResponseDto<?>> save(SignUpRequestDto dto)
            throws UserAlreadyExistsException;

    ResponseEntity<ApiResponseDto<?>> verifyRegistrationVerification(String code)
            throws UserVerificationFailedException;

    ResponseEntity<ApiResponseDto<?>> resendVerificationCode(String email)
            throws UserNotFoundException;

    // ⭐ THIS is the one causing your error
    ResponseEntity<ApiResponseDto<?>> verifyEmailAndSendForgotPasswordVerificationEmail(String email)
            throws UserNotFoundException;

    ResponseEntity<ApiResponseDto<?>> verifyForgotPasswordVerification(String code)
            throws UserVerificationFailedException;

    ResponseEntity<ApiResponseDto<?>> resetPassword(ResetPasswordRequestDto dto)
            throws UserNotFoundException;
}
