package itmo.soa.lab.discipline_service.exception.soap;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.ws.soap.server.endpoint.annotation.FaultCode;
import org.springframework.ws.soap.server.endpoint.annotation.SoapFault;

@SoapFault(faultCode = FaultCode.CLIENT)
public class ClientException extends RuntimeException {

    public ClientException(HttpStatus relatedHttpStatus, String msg) {
        super(
            String.format(
                "%s; %s",
                String.valueOf(relatedHttpStatus.value()),
                msg
            )
        );
    }

    public ClientException(HttpStatus relatedHttpStatus, List<String> details) {
        super(
            String.format(
                "%s; %s",
                String.valueOf(relatedHttpStatus.value()),
                details
                    .stream()
                    .reduce("", (sum, detail) ->
                        String.format("%s; %s", detail, sum)
                    )
            )
        );
    }
}
