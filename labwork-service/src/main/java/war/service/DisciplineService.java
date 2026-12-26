package war.service;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response.Status;
import java.util.List;
import war.exception.HttpStatusException;
import war.mapper.DisciplineMapper;
import war.model.dto.Discipline;
import war.model.dto.DisciplinePatch;
import war.model.entity.DisciplineEntity;
import war.model.repo.DisciplineQueryRepository;
import war.model.repo.DisciplineRepository;
import war.model.repo.LabworkRepository;

@ApplicationScoped
public class DisciplineService {

    @Inject
    DisciplineMapper mapper;

    @Inject
    DisciplineRepository disciplineRepo;

    @Inject
    LabworkRepository labworkRepo;

    @EJB
    DisciplineQueryRepository disciplineQueryRepo;

    // public PageInfo<DisciplineDto> getAll(GetResourceRequestParams params) {
    //     List<DisciplineEntity> page = disciplineQueryRepo.findAll(
    //         params.getSearch(),
    //         params.getSort(),
    //         params.getPage(),
    //         params.getSize()
    //     );
    //     long totalElements = disciplineQueryRepo.count(params.getSearch());
    //     long totalPages =
    //         (totalElements + params.getSize() - 1) / params.getSize();

    //     return PageInfo.<DisciplineDto>builder()
    //         .items(page.stream().map(mapper::toDto).toList())
    //         .page(params.getPage())
    //         .size(params.getSize())
    //         .totalPages(totalPages)
    //         .totalElements(totalElements)
    //         .build();
    // }

    public Discipline getById(String id) {
        DisciplineEntity discipline = disciplineRepo
            .findById(id)
            .orElseThrow(() ->
                new HttpStatusException(
                    Status.NOT_FOUND,
                    List.of(String.format("Discipline '%s' was not found", id))
                )
            );
        return mapper.toDto(discipline);
    }

    @Transactional
    public Discipline create(Discipline dto) {
        if (disciplineRepo.findById(dto.getName()).isPresent()) {
            throw new HttpStatusException(
                Status.CONFLICT,
                List.of(
                    String.format(
                        "Discipline '%s' already exists",
                        dto.getName()
                    )
                )
            );
        }

        DisciplineEntity discipline = mapper.toEntity(dto);
        discipline = disciplineRepo.save(discipline);
        return mapper.toDto(discipline);
    }

    @Transactional
    public Discipline update(String id, Discipline dto) {
        DisciplineEntity discipline = disciplineRepo
            .findById(id)
            .orElseThrow(() ->
                new HttpStatusException(
                    Status.NOT_FOUND,
                    List.of(String.format("Discipline '%s' was not found", id))
                )
            );

        if (discipline.getName().equals(dto.getName())) {
            mapper.updateFromPut(dto, discipline);
            discipline = disciplineRepo.update(discipline);
            return mapper.toDto(discipline);
        }

        if (disciplineRepo.findById(dto.getName()).isPresent()) {
            throw new HttpStatusException(
                Status.CONFLICT,
                List.of(
                    String.format(
                        "Discipline '%s' already exists",
                        dto.getName()
                    )
                )
            );
        }

        DisciplineEntity newDiscipline = mapper.toEntity(dto);
        return mapper.toDto(renameDiscipline(discipline, newDiscipline));
    }

    @Transactional
    public Discipline partialUpdate(String id, DisciplinePatch dto) {
        DisciplineEntity discipline = disciplineRepo
            .findById(id)
            .orElseThrow(() ->
                new HttpStatusException(
                    Status.NOT_FOUND,
                    List.of(String.format("Discipline '%s' was not found", id))
                )
            );

        if (
            dto.getName() == null || discipline.getName().equals(dto.getName())
        ) {
            mapper.updateFromPatch(dto, discipline);
            discipline = disciplineRepo.update(discipline);
            return mapper.toDto(discipline);
        }

        if (disciplineRepo.findById(dto.getName()).isPresent()) {
            throw new HttpStatusException(
                Status.CONFLICT,
                List.of(
                    String.format(
                        "Discipline '%s' already exists",
                        dto.getName()
                    )
                )
            );
        }

        DisciplineEntity newDiscipline = new DisciplineEntity();
        newDiscipline.setName(dto.getName());
        newDiscipline.setLabsCount(
            dto.getLabsCount() != null
                ? dto.getLabsCount()
                : discipline.getLabsCount()
        );

        return mapper.toDto(renameDiscipline(discipline, newDiscipline));
    }

    private DisciplineEntity renameDiscipline(
        DisciplineEntity discipline,
        DisciplineEntity newDiscipline
    ) {
        newDiscipline = disciplineRepo.save(newDiscipline);
        labworkRepo.reassignDiscipline(discipline.getName(), newDiscipline);
        disciplineRepo.delete(discipline);
        return newDiscipline;
    }

    @Transactional
    public void delete(String id) {
        disciplineRepo
            .findById(id)
            .orElseThrow(() ->
                new HttpStatusException(
                    Status.NOT_FOUND,
                    List.of(String.format("Discipline '%s' was not found", id))
                )
            );
        disciplineRepo.deleteById(id);
    }
}
