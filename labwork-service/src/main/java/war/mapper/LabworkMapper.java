package war.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import war.model.dto.Labwork;
import war.model.dto.LabworkPatchRequest;
import war.model.dto.LabworkRequest;
import war.model.entity.LabworkEntity;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA_CDI)
public interface LabworkMapper {
    Labwork toDto(LabworkEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    @Mapping(target = "discipline", ignore = true)
    LabworkEntity toEntity(LabworkRequest dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "discipline", ignore = true)
    void updateFromPut(LabworkRequest req, @MappingTarget LabworkEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    @Mapping(target = "discipline", ignore = true)
    @BeanMapping(
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
    )
    void updateFromPatch(
        LabworkPatchRequest req,
        @MappingTarget LabworkEntity entity
    );
}
