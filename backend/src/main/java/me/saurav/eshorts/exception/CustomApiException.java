package me.saurav.eshorts.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;

@Getter
public class CustomApiException extends RuntimeException {
    private HttpStatus httpStatus;
    private String errMessage;

    public CustomApiException(HttpStatus status, String errMessage) {
        super("invalid request");
        this.httpStatus = status;
        this.errMessage = errMessage;
    }
}
