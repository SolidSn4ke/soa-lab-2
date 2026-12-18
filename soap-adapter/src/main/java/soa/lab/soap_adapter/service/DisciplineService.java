package soa.lab.soap_adapter.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soa.lab.soap_adapter.model.dto.Discipline;
import soa.lab.soap_adapter.model.dto.MakeHardcoreRequest;
import soa.lab.soap_adapter.model.dto.MakeHardcoreResponse;
import soa.lab.soap_adapter.model.dto.RemoveLabWorkRequest;

@Service
@RequiredArgsConstructor
public class DisciplineService {

    private final DisciplineClient disciplineClient;

    public Discipline makeHardcore(String disciplineId) {
        MakeHardcoreRequest request = new MakeHardcoreRequest();
        request.setId(disciplineId);
        MakeHardcoreResponse response = disciplineClient.makeHardcore(request);
        return response.getDicipline();
    }

    public void removeLabwork(String disciplineId, Integer labworkId) {
        RemoveLabWorkRequest request = new RemoveLabWorkRequest();
        request.setId(disciplineId);
        request.setLabworkId(labworkId);
        disciplineClient.removeLabwork(request);
    }
}
