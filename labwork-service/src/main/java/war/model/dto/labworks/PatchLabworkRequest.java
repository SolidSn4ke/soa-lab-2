package war.model.dto.labworks;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import war.model.dto.coordinates.PatchCoordinatesRequest;

@Getter
@Setter
@XmlRootElement(name = "LabWork")
@XmlAccessorType(XmlAccessType.FIELD)
@NoArgsConstructor
public class PatchLabworkRequest {
    @Size(max = 255, message = "Name must not exceed 255 characters")
    private String name;

    @Valid
    private PatchCoordinatesRequest coordinates;

    @Min(value = 1)
    private Long minimalPoint;

    @Min(value = 1)
    private Long averagePoint;

    @Size(max = 255, message = "Difficulty must not exceed 255 characters")
    private String difficulty;

    private String disciplineId;
}
