package soa.lab.soap_adapter.exception;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class ApiException extends RuntimeException {

    HttpStatus status;
    List<String> details = new ArrayList<>();

    public ApiException(HttpStatus status, List<String> details) {
        super(
            details
                .stream()
                .reduce("", (sum, detail) ->
                    String.format("%s; %s", sum, detail)
                )
        );
        this.status = status;
        this.details = details;
    }
}
