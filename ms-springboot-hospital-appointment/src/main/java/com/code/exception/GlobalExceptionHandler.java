package com.code.exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(ResultNotFoundException.class)
	public ResponseEntity<?> ResourceNotFound(ResultNotFoundException ex,WebRequest request){
	ErrorDetail errordetail= new ErrorDetail(new Date(),ex.getMessage(),request.getDescription(false));
	return new ResponseEntity<> (errordetail, HttpStatus.NOT_FOUND);
	}
	
	   @ExceptionHandler(Exception.class)
	    public ResponseEntity<?> globleExcpetionHandler(Exception ex, WebRequest request) {
	        ErrorDetail errorDetails = new ErrorDetail(new Date(), ex.getMessage(), request.getDescription(false));
	        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
}
