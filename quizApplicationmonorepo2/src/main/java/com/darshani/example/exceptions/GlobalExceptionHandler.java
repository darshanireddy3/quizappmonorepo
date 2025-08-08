package com.darshani.example.exceptions;



import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice
public class GlobalExceptionHandler {
	public ResponseEntity<error> handleQuestionNotFound(QUESTION_NOT_FOUND_EXCEPTION ex){
		error err=new error(ex.getMessage(),"QUESTION_NOT_FOUND_EXCEPTION");
		return new ResponseEntity<>(err,HttpStatus.NOT_FOUND);
		
	}
	
	
	

}
