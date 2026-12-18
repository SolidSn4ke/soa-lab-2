package itmo.soa.lab.discipline_service.service;

import itmo.soa.lab.discipline_service.exception.soap.ClientException;
import itmo.soa.lab.discipline_service.model.dto.labwork.Labwork;
import java.util.List;
import lab.soa.discipline_service.Discipline;
import lab.soa.discipline_service.MakeHardcoreRequest;
import lab.soa.discipline_service.MakeHardcoreResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
// TODO: Logs
public class DisciplineService {

    private final LabworkClient client;

    public void remove(String disciplineId, int labworkId) {
        validateDisciplineId(disciplineId);
        client.getDiscipline(disciplineId);
        Labwork labwork = client.getLabwork(labworkId);
        if (
            labwork.discipline() == null ||
            !disciplineId.equals(labwork.discipline().getName())
        ) {
            throw new ClientException(
                HttpStatus.CONFLICT,
                "Labwork does not belong to discipline '" + disciplineId + "'"
            );
        }
        client.deleteLabwork(labworkId);
    }

    public MakeHardcoreResponse makeHardcore(MakeHardcoreRequest request) {
        String disciplineId = request.getId();
        validateDisciplineId(disciplineId);

        log.info(String.format("fetching discipline %s", disciplineId));
        Discipline discipline = client.getDiscipline(disciplineId);
        log.info(String.format("receive %s", discipline.getName()));

        MakeHardcoreResponse response = new MakeHardcoreResponse();

        List<Integer> labworksIds = client
            .getLabworks()
            .stream()
            .filter(
                lab ->
                    lab.discipline() != null &&
                    !disciplineId.equals(lab.discipline().getName())
            )
            .limit(10)
            .map(e -> e.id())
            .toList();

        if (!labworksIds.isEmpty()) {
            client.assignBatch(labworksIds, disciplineId);
        }

        response.setDicipline(discipline);
        return response;
    }

    private void validateDisciplineId(String id) {
        if (id.isBlank()) {
            throw new ClientException(
                HttpStatus.BAD_REQUEST,
                "Discipline identifier must not be blank"
            );
        }
    }
}
