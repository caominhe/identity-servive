package com.caominh.identity_service.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum ErrorCode {

    UNCATEGORIZED_EXCEPTION(9999,"Uncategorized Exception!", HttpStatus.INTERNAL_SERVER_ERROR),
    USER_EXISTED(1001, "User Existed!",HttpStatus.BAD_REQUEST),
    INVALID_KEY(1001, "Uncategorized error", HttpStatus.BAD_REQUEST),
    USER_NOT_EXISTED(1002, "User NOT Existed!",HttpStatus.NOT_FOUND),
    USERNAME_INVALID(1003, "Username must be at least {min} characters",HttpStatus.BAD_REQUEST),
    PASSWORD_INVALID(1004, "Password must be at least {min} characters",HttpStatus.BAD_REQUEST),
    UNAUTHENTICATED(1006,"UN_Authenticated!",HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(1007,"You don't have permission", HttpStatus.FORBIDDEN),
    INVALID_DOB(1008, "Your age must be at least {min}", HttpStatus.BAD_REQUEST)
    ;

    private int code;
    private String message;
    private HttpStatusCode statusCode;

}
