package itmo.soa.lab.discipline_service.service;

import itmo.soa.lab.discipline_service.exception.soap.ClientException;
import itmo.soa.lab.discipline_service.exception.soap.ServerException;
import itmo.soa.lab.discipline_service.model.dto.ErrorMsg;
import itmo.soa.lab.discipline_service.model.dto.PageInfo;
import itmo.soa.lab.discipline_service.model.dto.labwork.BatchAssignRequestBody;
import itmo.soa.lab.discipline_service.model.dto.labwork.Labwork;
import java.util.ArrayList;
import java.util.List;
import lab.soa.discipline_service.Discipline;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Component
@RequiredArgsConstructor
@Slf4j
// TODO: Logs and try catch around client calls
public class LabworkClient {

    private final RestClient client;

    public Discipline getDiscipline(String id) {
        log.info(String.format("Calling /disciplines/%s", id));
        try {
            return client
                .get()
                .uri("/disciplines/{id}", id)
                .retrieve()
                .body(Discipline.class);
        } catch (RestClientResponseException e) {
            if (e.getStatusCode().is4xxClientError()) {
                ErrorMsg msg = e.getResponseBodyAs(ErrorMsg.class);
                throw new ClientException(
                    HttpStatus.valueOf(e.getStatusCode().value()),
                    msg.getDetails()
                );
            } else throw new ServerException();
        }
    }

    public Labwork getLabwork(int id) {
        log.info(String.format("Calling /labworks/%d", id));
        try {
            return client
                .get()
                .uri("/labworks/{id}", id)
                .retrieve()
                .body(Labwork.class);
        } catch (RestClientResponseException e) {
            if (e.getStatusCode().is4xxClientError()) {
                ErrorMsg msg = e.getResponseBodyAs(ErrorMsg.class);
                throw new ClientException(
                    HttpStatus.valueOf(e.getStatusCode().value()),
                    msg.getDetails()
                );
            } else throw new ServerException();
        }
    }

    public List<Labwork> getLabworks() {
        List<Labwork> result = new ArrayList<>();
        for (int page = 0; ; page++) {
            int currentPage = page;
            PageInfo<Labwork> response = client
                .get()
                .uri(uri ->
                    uri
                        .path("/labworks")
                        .queryParam("page", currentPage)
                        .queryParam("size", 100)
                        .queryParam("sort", "id,asc")
                        .build()
                )
                .retrieve()
                .body(new ParameterizedTypeReference<PageInfo<Labwork>>() {});
            if (response.items != null) {
                result.addAll(response.items);
            }
            if (page + 1 >= response.totalPages) {
                return result;
            }
        }
    }

    public void assignBatch(List<Integer> labworkIds, String disciplineId) {
        client
            .post()
            .uri("/labworks/batch")
            .contentType(MediaType.APPLICATION_XML)
            .body(new BatchAssignRequestBody(disciplineId, labworkIds))
            .retrieve()
            .toBodilessEntity();
    }

    public void deleteLabwork(int id) {
        client.delete().uri("/labworks/{id}", id).retrieve().toBodilessEntity();
    }
}
