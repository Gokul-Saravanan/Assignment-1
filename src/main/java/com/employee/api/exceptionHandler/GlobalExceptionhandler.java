package com.employee.api.exceptionHandler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.employee.api.customException.InvalidInputException;
import com.employee.api.customException.ResourceNotFoundException;
import com.employee.api.model.Error;
import com.employee.api.util.UtilityClass;

@RestControllerAdvice
public class GlobalExceptionhandler {

	@Autowired
	UtilityClass utility;

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Error> handleResourceNotFoundException(ResourceNotFoundException ex) {
		Error error = new Error();
		error.setError("Resource Not Found");
		error.setTimestamp(utility.getTimeStamp());
		error.setDetails(ex.getMessage());
		return new ResponseEntity<Error>(error, HttpStatus.BAD_REQUEST);

	}

	@ExceptionHandler(InvalidInputException.class)
	public ResponseEntity<Error> handleInvalidInputException(InvalidInputException ex) {
		Error error = new Error();
		error.setError("Invalid Input");
		error.setTimestamp(utility.getTimeStamp());
		error.setDetails(ex.getMessage());
		return new ResponseEntity<Error>(error, HttpStatus.BAD_REQUEST);
	}

}
