package war.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import war.model.dto.Discipline;
import war.model.dto.DisciplinePatch;
import war.model.entity.DisciplineEntity;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA_CDI)
public interface DisciplineMapper {
    Discipline toDto(DisciplineEntity entity);

    @Mapping(target = "version", ignore = true)
    @Mapping(target = "labworks", ignore = true)
    DisciplineEntity toEntity(Discipline dto);

    @Mapping(target = "version", ignore = true)
    @Mapping(target = "labworks", ignore = true)
    void updateFromPut(Discipline dto, @MappingTarget DisciplineEntity entity);

    @Mapping(target = "version", ignore = true)
    @Mapping(target = "labworks", ignore = true)
    @BeanMapping(
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
    )
    void updateFromPatch(
        DisciplinePatch dto,
        @MappingTarget DisciplineEntity entity
    );
}
