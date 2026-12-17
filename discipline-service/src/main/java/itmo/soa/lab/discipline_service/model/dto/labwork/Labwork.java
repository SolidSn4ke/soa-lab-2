package itmo.soa.lab.discipline_service.model.dto.labwork;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import itmo.soa.lab.discipline_service.model.dto.enums.Difficulty;
import lab.soa.discipline_service.DisciplineDto;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Labwork(
    int id,
    Difficulty difficulty,
    DisciplineDto discipline
) {}
