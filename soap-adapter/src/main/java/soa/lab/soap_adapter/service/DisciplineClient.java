package soa.lab.soap_adapter.service;

import java.util.Arrays;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.ws.client.WebServiceIOException;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.SoapFaultClientException;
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
        } catch (SoapFaultClientException e) {
            String[] msgs = e.getFaultStringOrReason().split(";");
            throw new ApiException(
                HttpStatus.valueOf(Integer.valueOf(msgs[0])),
                Arrays.stream(msgs, 1, msgs.length)
                    .map(String::trim)
                    .filter(msg -> !msg.isBlank())
                    .toList()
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
        } catch (SoapFaultClientException e) {
            String[] msgs = e.getFaultStringOrReason().split(";");
            throw new ApiException(
                HttpStatus.valueOf(Integer.valueOf(msgs[0])),
                Arrays.stream(msgs, 1, msgs.length)
                    .map(String::trim)
                    .filter(msg -> !msg.isBlank())
                    .toList()
            );
        }
    }
}
