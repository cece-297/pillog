package com.pillog.backend.nutrient.exception;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//nutrient 폴더의 예외만 잡는 전역예외처리기임
@RestControllerAdvice(basePackages = "com.pillog.backend.nutrient")
public class NutrientExceptionHandler {
	private static final Logger log = LoggerFactory.getLogger(NutrientExceptionHandler.class);

	//제외어 10개 초과
	@ExceptionHandler(TooManyExcludes.class)
	public ResponseEntity<ErrorResponse> handleTooManyExcludes(TooManyExcludes e) {
		log.warn("제외어 개수 초과: {}", e.getMessage());
		return ResponseEntity.badRequest().body(new ErrorResponse("TOO_MANY_EXCLUDES", e.getMessage()));
	}
	
	//검색필터 ModelAttribute 바인딩 실패
	@ExceptionHandler(BindException.class)
	public ResponseEntity<ErrorResponse> handleBindException(BindException e) {
		log.warn("잘못된 입력 값: {}", e.getFieldErrors());
		return ResponseEntity.badRequest().body(new ErrorResponse("INVALID_PARAMETER", "요청한 값의 형식이 올바르지 않습니다"));
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleUnknown(Exception e) {
		log.error("nutrient 처리 중 예외", e); //e를 패러미터로 넣으면 스택트레이스 찍힘
		return ResponseEntity.internalServerError().body(new ErrorResponse("INTERNAL_ERROR", "일시적인 오류가 발생했습니다."));
	}
}
