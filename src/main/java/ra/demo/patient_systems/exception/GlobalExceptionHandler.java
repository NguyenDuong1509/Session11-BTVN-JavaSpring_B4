package ra.demo.patient_systems.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseError> handleException(Exception e){

        log.error("Lỗi hệ thống xảy ra:", e);

        ApiResponseError error = new ApiResponseError(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Có lỗi xảy ra trong hệ thống!"
        );

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
