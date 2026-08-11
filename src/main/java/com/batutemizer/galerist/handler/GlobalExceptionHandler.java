package com.batutemizer.galerist.handler;

import com.batutemizer.galerist.exception.BaseException;
import com.batutemizer.galerist.exception.MessageType;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Date;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BaseException.class)
    public ApiError<String> handleBaseException(
            BaseException baseException,
            WebRequest webRequest) {

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

        if (baseException.getErrorMessage().getMessageType() == MessageType.NO_RECORD_EXIST) {
            status = HttpStatus.NOT_FOUND;
        }

        return createApiError(
                baseException.getMessage(),
                webRequest,
                status
        );
    }

    public <E> ApiError<E> createApiError(
            E message,
            WebRequest webRequest,
            HttpStatus status) {

        ApiError<E> apiError = new ApiError<>();

        apiError.setStatus(status.value());

        Exception<E> exception = new Exception<>();

        exception.setPath(webRequest.getDescription(false));
        exception.setCreateTime(new Date());
        exception.setMessage(message);

        apiError.setException(exception);

        return apiError;
    }
}

