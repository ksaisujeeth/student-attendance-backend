package com.saisujeeth.studentattendance.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


/* Thrown when attendance breaks a rule (e.g., marked twice in one day) */
@ResponseStatus(HttpStatus.BAD_REQUEST)         // returns 400
public class InvalidAttendanceException extends RuntimeException {

	public InvalidAttendanceException (String message) {
		super(message);
	}
}
