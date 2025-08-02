package com.saisujeeth.studentattendance.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


/* Thrown when you try to add the same student twice */
@ResponseStatus(HttpStatus.NOT_FOUND)   // returns 400
public class DuplicateStudentException extends RuntimeException {

    public DuplicateStudentException(String message) {
        super(message);
    }
}
