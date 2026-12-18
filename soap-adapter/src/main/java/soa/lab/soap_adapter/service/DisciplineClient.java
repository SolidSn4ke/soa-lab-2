package soa.lab.soap_adapter.service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.ws.client.WebServiceIOException;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import soa.lab.soap_adapter.exception.ApiException;
import soa.lab.soap_adapter.model.dto.MakeHardcoreRequest;
import soa.lab.soap_adapter.model.dto.MakeHardcoreResponse;
import soa.lab.soap_adapter.model.dto.RemoveLabWorkRequest;
import soa.lab.soap_adapter.model.dto.RemoveLabWorkResponse;

public class DisciplineClient extends WebServiceGatewaySupport {

    public MakeHardcoreResponse makeHardcore(MakeHardcoreRequest request) {
        try {
            return (MakeHardcoreResponse) getWebServiceTemplate().marshalSendAndReceive(
                request
            );
        } catch (WebServiceIOException e) {
            throw new ApiException(
                HttpStatus.SERVICE_UNAVAILABLE,
                List.of("Discipline service is unreachable")
            );
        }
    }

    public RemoveLabWorkResponse removeLabwork(RemoveLabWorkRequest request) {
        try {
            return (RemoveLabWorkResponse) getWebServiceTemplate().marshalSendAndReceive(
                request
            );
        } catch (WebServiceIOException e) {
            throw new ApiException(
                HttpStatus.SERVICE_UNAVAILABLE,
                List.of("Discipline service is unreachable")
            );
        }
    }
}
