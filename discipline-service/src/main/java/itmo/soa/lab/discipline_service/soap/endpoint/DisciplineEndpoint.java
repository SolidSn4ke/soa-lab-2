package itmo.soa.lab.discipline_service.soap.endpoint;

import itmo.soa.lab.discipline_service.service.DisciplineService;
import lab.soa.discipline_service.MakeHardcoreRequest;
import lab.soa.discipline_service.MakeHardcoreResponse;
import lab.soa.discipline_service.RemoveLabWorkRequest;
import lab.soa.discipline_service.RemoveLabWorkResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
@RequiredArgsConstructor
public class DisciplineEndpoint {

    final DisciplineService disciplineService;

    static final String NAMESPACE = "http://soa.lab/discipline_service";

    @PayloadRoot(namespace = NAMESPACE, localPart = "MakeHardcoreRequest")
    @ResponsePayload
    public MakeHardcoreResponse makeHardcore(
        @RequestPayload MakeHardcoreRequest request
    ) {
        return disciplineService.makeHardcore(request);
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "RemoveLabWorkRequest")
    @ResponsePayload
    public RemoveLabWorkResponse removeLabwork(
        @RequestPayload RemoveLabWorkRequest request
    ) {
        disciplineService.remove(request.getId(), request.getLabworkId());
        return new RemoveLabWorkResponse();
    }
}
