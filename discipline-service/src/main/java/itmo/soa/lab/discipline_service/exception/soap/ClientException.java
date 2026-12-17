package itmo.soa.lab.discipline_service.exception.soap;

import java.util.List;
import org.springframework.ws.soap.server.endpoint.annotation.FaultCode;
import org.springframework.ws.soap.server.endpoint.annotation.SoapFault;

@SoapFault(faultCode = FaultCode.CLIENT)
public class ClientException extends RuntimeException {

    public ClientException(String msg) {
        super(msg);
    }

    public ClientException(List<String> details) {
        super(
            details
                .stream()
                .reduce("", (sum, detail) ->
                    String.format("%s; %s", sum, detail)
                )
        );
    }
}
