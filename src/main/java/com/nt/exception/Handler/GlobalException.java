package com.nt.exception.Handler;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.nt.exception.NotFoundException;
import com.nt.response.ApiResponse;

@ControllerAdvice
public class GlobalException {

	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<ApiResponse<ExceptionResponse>> notFoundException(NotFoundException ex) {
		ExceptionResponse response = new ExceptionResponse(ex.getMessage(), HttpStatus.NOT_FOUND.value(), new Date());
		ApiResponse<ExceptionResponse> apiResponse=ApiResponse.<ExceptionResponse>builder()
				.status(false).message(ex.getMessage()).data(response).build();
		return ResponseEntity.ok(apiResponse);
	}

}
