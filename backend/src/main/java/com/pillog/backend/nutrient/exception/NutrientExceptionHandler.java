package com.pillog.backend.nutrient.exception;



import org.apache.catalina.connector.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

//nutrient 폴더의 예외만 잡는 전역예외처리기임
@RestControllerAdvice(basePackages = "com.pillog.backend.nutrient")
public class NutrientExceptionHandler {
	private static final Logger log = LoggerFactory.getLogger(NutrientExceptionHandler.class);

	//제외어 10개 초과
	@ExceptionHandler(TooManyExcludes.class)
	public ResponseEntity<ErrorResponse> handleTooManyExcludes(TooManyExcludes e) {
		log.warn("{}", e.getMessage());
		return ResponseEntity.badRequest().body(new ErrorResponse("TOO_MANY_EXCLUDES", e.getMessage()));
	}
	
	//없는 제품id 조회
	@ExceptionHandler(ProductNotFound.class)
	public ResponseEntity<ErrorResponse> handleProductNotFound(ProductNotFound e) {
		log.warn("{}", e.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse("PRODUCT_NOT_FOUND", e.getMessage()));
	}
	
	//없는 리뷰id 조회
	@ExceptionHandler(ReviewNotFound.class)
	public ResponseEntity<ErrorResponse> handleReviewNotFound(ReviewNotFound e) {
		log.warn("{}", e.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse("REVIEW_NOT_FOUND", e.getMessage()));
	}
	
	//별점, 내용 검증 실패
	@ExceptionHandler(InvalidReview.class)
	public ResponseEntity<ErrorResponse> handleInvalidReview(InvalidReview e) {
		log.warn("{}", e.getMessage());
		return ResponseEntity.badRequest().body(new ErrorResponse("INVALID_REVIEW", e.getMessage()));
	}
	
	//같은 제품에 리뷰 중복 등록
	@ExceptionHandler(ReviewAlreadyExists.class)
	public ResponseEntity<ErrorResponse> handleReviewAlreadyExists(ReviewAlreadyExists e) {
		log.warn("{}", e.getMessage());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErrorResponse("REVIEW_ALREADY_EXISTS", e.getMessage()));
	}
	
	//요청 본문이 없거나 JSON 형식, 타입이 잘못됨
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException e) {
		log.warn("요청 본문 읽기 실패 : {}", e.getMessage());
		return ResponseEntity.badRequest().body(new ErrorResponse("INVALID_REQUEST_BODY", "요청 본문이 없거나 형식이 올바르지 않습니다"));
	}
	
	//요청 패러미터 바인딩 실패
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ErrorResponse> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e) {
		log.warn("타입 변환 실패 : {} = {}", e.getName(), e.getValue());
		return ResponseEntity.badRequest().body(new ErrorResponse("INVALID_PARAMETER", "요청한 값의 형식이 올바르지 않습니다"));
	}
	
	//ModelAttribute 바인딩 실패
	@ExceptionHandler(BindException.class)
	public ResponseEntity<ErrorResponse> handleBindException(BindException e) {
		log.warn("잘못된 입력 값: {}", e.getFieldErrors());
		return ResponseEntity.badRequest().body(new ErrorResponse("INVALID_PARAMETER", "요청한 값의 형식이 올바르지 않습니다"));
	}
	
	//500에러
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleUnknown(Exception e) {
		log.error("nutrient 처리 중 예외", e); //e를 패러미터로 넣으면 스택트레이스 찍힘
		return ResponseEntity.internalServerError().body(new ErrorResponse("INTERNAL_ERROR", "일시적인 오류가 발생했습니다."));
	}
}
