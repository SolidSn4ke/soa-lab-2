package itmo.soa.lab.discipline_service.exception.soap;

import org.springframework.ws.soap.server.endpoint.annotation.FaultCode;
import org.springframework.ws.soap.server.endpoint.annotation.SoapFault;

@SoapFault(
    faultCode = FaultCode.SERVER,
    faultStringOrReason = "Unexpected error occured while processing the request"
)
public class ServerException extends RuntimeException {}
