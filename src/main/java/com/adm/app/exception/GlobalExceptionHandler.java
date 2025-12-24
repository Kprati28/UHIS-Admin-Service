package com.adm.app.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.adm.app.dto.ApiError;

import lombok.extern.slf4j.Slf4j;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {


	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException e) {

		Map<String, String> errors = new HashMap<>();

		e.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

		return new ResponseEntity<Map<String, String>>(errors, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<String>handleInvalidJson(HttpMessageNotReadableException e){
		log.warn(e.getMessage());
		return new ResponseEntity<String>("Invalid Request Body",HttpStatus.BAD_REQUEST);
		
	}
	
	@ExceptionHandler(UserAlreadyExistsException.class)
	public ResponseEntity<ApiError>handleUserAlreadyExistsException(UserAlreadyExistsException e){
		log.warn(e.getMessage());
		return new ResponseEntity<ApiError>(new ApiError("User_Already_Exists",e.getMessage()),HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ApiError> handleUserNotFound(UserNotFoundException e) {
		log.warn(e.getMessage());
		return new ResponseEntity<>(new ApiError("USER_NOT_FOUND", e.getMessage()), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(PlanNotFoundException.class)
	public ResponseEntity<ApiError>handlePlanNotFound(PlanNotFoundException e) {
		log.warn(e.getMessage());
		return new ResponseEntity<>(new ApiError("PLAN_NOT_FOUND", e.getMessage()), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(PlanAlreadyExistsException.class)
	public ResponseEntity<ApiError>handlePlanAlreadyExistsException(PlanAlreadyExistsException e) {
		log.warn(e.getMessage());
		return new ResponseEntity<>(new ApiError("PLAN_ALREADY_EXISTS", e.getMessage()), HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(ProblemOccuredException.class)
	public ResponseEntity<ApiError>handleProblemOccuredException(ProblemOccuredException e){
		log.warn(e.getMessage());
		return new ResponseEntity<ApiError>(new ApiError("PROBLEM_OCCURED",e.getMessage()),HttpStatus.BAD_REQUEST);
	}


}
