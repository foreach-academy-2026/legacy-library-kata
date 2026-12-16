package com.legacylibrary.api;

import com.legacylibrary.exception.BookAlreadyBorrowedException;
import com.legacylibrary.exception.BookNotBorrowableException;
import com.legacylibrary.exception.BookNotFoundException;
import com.legacylibrary.exception.LibraryException;
import com.legacylibrary.exception.LoanLimitExceededException;
import com.legacylibrary.exception.UserNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler({BookNotFoundException.class, UserNotFoundException.class})
    public ProblemDetail notFound(LibraryException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler({BookAlreadyBorrowedException.class, BookNotBorrowableException.class,
            LoanLimitExceededException.class})
    public ProblemDetail conflict(LibraryException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}
