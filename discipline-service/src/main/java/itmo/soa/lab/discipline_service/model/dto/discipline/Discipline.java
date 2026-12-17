package itmo.soa.lab.discipline_service.model.dto.discipline;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonRootName;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonRootName("Discipline")
@Deprecated
public record Discipline(String name, long labsCount) {}
