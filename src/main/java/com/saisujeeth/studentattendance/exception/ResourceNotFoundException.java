package com.saisujeeth.studentattendance.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


/* Thrown when a student or attendance record is missing */
@ResponseStatus(HttpStatus.NOT_FOUND)			// returns 404
public class ResourceNotFoundException extends RuntimeException {

	public ResourceNotFoundException(String message) {
		super(message);		// passes the message to RuntimeException
	}
}
