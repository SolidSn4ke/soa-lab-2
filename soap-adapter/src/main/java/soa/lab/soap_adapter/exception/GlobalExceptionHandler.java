package soa.lab.soap_adapter.exception;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.RestClientException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.ws.client.WebServiceIOException;
import soa.lab.soap_adapter.model.dto.ErrorMsg;

@RestControllerAdvice
// TODO: hanlde SoapFaultClientException
public class GlobalExceptionHandler {

    private static final DateTimeFormatter TIMESTAMP_FORMAT =
        new DateTimeFormatterBuilder().appendInstant(3).toFormatter();

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ErrorMsg> handleApi(ApiException exception) {
        return error(exception.getStatus(), exception.getDetails());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorMsg> handleInvalidId(
        MethodArgumentTypeMismatchException exception
    ) {
        return error(
            HttpStatus.BAD_REQUEST,
            List.of("Invalid identifier: " + exception.getName())
        );
    }

    @ExceptionHandler(WebServiceIOException.class)
    public ResponseEntity<ErrorMsg> handleWSUnreachable(
        WebServiceIOException exception
    ) {
        return error(
            HttpStatus.SERVICE_UNAVAILABLE,
            List.of("Discipline service is unreachable")
        );
    }

    @ExceptionHandler(RestClientException.class)
    public ResponseEntity<ErrorMsg> handleRestClient(
        RestClientException exception
    ) {
        return error(
            HttpStatus.SERVICE_UNAVAILABLE,
            List.of("External service unavailable: " + exception.getMessage())
        );
    }

    // @ExceptionHandler(Exception.class)
    // public ResponseEntity<ErrorMsg> handleUnexpected(Exception exception) {
    //     return error(
    //         HttpStatus.INTERNAL_SERVER_ERROR,
    //         List.of(
    //             "An internal server error occurred while processing the request"
    //         )
    //     );
    // }

    private ResponseEntity<ErrorMsg> error(
        HttpStatus status,
        List<String> details
    ) {
        return ResponseEntity.status(status)
            .contentType(MediaType.APPLICATION_XML)
            .body(
                new ErrorMsg(
                    status.getReasonPhrase(),
                    TIMESTAMP_FORMAT.format(Instant.now()),
                    details
                )
            );
    }
}
