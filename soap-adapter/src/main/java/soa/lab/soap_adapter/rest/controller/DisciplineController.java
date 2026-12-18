package soa.lab.soap_adapter.rest.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import soa.lab.soap_adapter.model.dto.Discipline;
import soa.lab.soap_adapter.service.DisciplineService;

@RestController
@RequestMapping(
    value = "/bars/discipline/{discipline-id}",
    produces = MediaType.APPLICATION_XML_VALUE
)
@RequiredArgsConstructor
public class DisciplineController {

    private final DisciplineService service;

    @DeleteMapping("/labwork/{labwork-id}/remove")
    public ResponseEntity<Void> remove(
        @PathVariable("discipline-id") String disciplineId,
        @PathVariable("labwork-id") Integer labworkId
    ) {
        service.removeLabwork(disciplineId, labworkId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/make-hardcore")
    public Discipline makeHardcore(
        @PathVariable("discipline-id") String disciplineId
    ) {
        return service.makeHardcore(disciplineId);
    }
}
