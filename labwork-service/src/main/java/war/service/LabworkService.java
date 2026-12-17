package war.service;

import jakarta.data.Limit;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response.Status;
import java.time.ZonedDateTime;
import java.util.List;
import war.exception.HttpStatusException;
import war.mapper.LabworkMapper;
import war.model.dto.GetResourceRequestParams;
import war.model.dto.PageInfo;
import war.model.dto.enums.Difficulty;
import war.model.dto.labworks.CreateLabworkRequest;
import war.model.dto.labworks.LabworkDto;
import war.model.dto.labworks.PatchLabworkRequest;
import war.model.entity.DisciplineEntity;
import war.model.entity.LabworkEntity;
import war.model.repo.DisciplineRepository;
import war.model.repo.LabworkQueryRepository;
import war.model.repo.LabworkRepository;

@ApplicationScoped
public class LabworkService {

    @Inject
    LabworkMapper mapper;

    @Inject
    LabworkRepository labworkRepo;

    @Inject
    DisciplineRepository disciplineRepo;

    @EJB
    LabworkQueryRepository labworkQueryRepository;

    public PageInfo<LabworkDto> getAll(GetResourceRequestParams params) {
        List<LabworkEntity> page = labworkQueryRepository.findAll(
            params.getSearch(),
            params.getSort(),
            params.getPage(),
            params.getSize()
        );
        long totalElements = labworkQueryRepository.count(params.getSearch());
        long totalPages =
            (totalElements + params.getSize() - 1) / params.getSize();

        return PageInfo.<LabworkDto>builder()
            .items(page.stream().map(mapper::toDto).toList())
            .page(params.getPage())
            .size(params.getSize())
            .totalPages(totalPages)
            .totalElements(totalElements)
            .build();
    }

    public LabworkDto getById(Integer id) {
        LabworkEntity entity = labworkRepo
            .findById(id)
            .orElseThrow(() ->
                new HttpStatusException(
                    Status.NOT_FOUND,
                    List.of(
                        String.format("Labwork with id '%s' was not found", id)
                    )
                )
            );
        return mapper.toDto(entity);
    }

    @Transactional
    public LabworkDto create(CreateLabworkRequest req) {
        DisciplineEntity discipline = disciplineRepo
            .findById(req.getDisciplineId())
            .orElseThrow(() ->
                new HttpStatusException(
                    Status.NOT_FOUND,
                    List.of(
                        String.format(
                            "Discipline '%s' was not found",
                            req.getDisciplineId()
                        )
                    )
                )
            );
        LabworkEntity entity = mapper.toEntity(req);

        setDifficultyIfValid(entity, req.getDifficulty());
        entity.setCreationDate(ZonedDateTime.now());
        entity.setDiscipline(discipline);
        entity = labworkRepo.save(entity);
        return mapper.toDto(entity);
    }

    @Transactional
    public LabworkDto update(Integer id, CreateLabworkRequest req) {
        LabworkEntity entity = labworkRepo
            .findById(id)
            .orElseThrow(() ->
                new HttpStatusException(
                    Status.NOT_FOUND,
                    List.of(
                        String.format("Labwork with id '%s' was not found", id)
                    )
                )
            );
        DisciplineEntity discipline = disciplineRepo
            .findById(req.getDisciplineId())
            .orElseThrow(() ->
                new HttpStatusException(
                    Status.NOT_FOUND,
                    List.of(
                        String.format(
                            "Discipline '%s' was not found",
                            req.getDisciplineId()
                        )
                    )
                )
            );

        mapper.updateFromPut(req, entity);
        setDifficultyIfValid(entity, req.getDifficulty());
        entity.setDiscipline(discipline);
        entity = labworkRepo.update(entity);
        return mapper.toDto(entity);
    }

    @Transactional
    public LabworkDto partialUpdate(Integer id, PatchLabworkRequest req) {
        LabworkEntity entity = labworkRepo
            .findById(id)
            .orElseThrow(() ->
                new HttpStatusException(
                    Status.NOT_FOUND,
                    List.of(
                        String.format("Labwork with id '%s' was not found", id)
                    )
                )
            );
        mapper.updateFromPatch(req, entity);
        if (req.getDisciplineId() != null && !req.getDisciplineId().isBlank()) {
            DisciplineEntity discipline = disciplineRepo
                .findById(req.getDisciplineId())
                .orElseThrow(() ->
                    new HttpStatusException(
                        Status.NOT_FOUND,
                        List.of(
                            String.format(
                                "Discipline '%s' was not found",
                                req.getDisciplineId()
                            )
                        )
                    )
                );
            entity.setDiscipline(discipline);
        }
        setDifficultyIfValid(entity, req.getDifficulty());
        entity = labworkRepo.update(entity);
        return mapper.toDto(entity);
    }

    @Transactional
    public void delete(Integer id) {
        labworkRepo.deleteById(id);
    }

    @Transactional
    public void deleteByDifficulty(Difficulty difficulty) {
        List<LabworkEntity> list = labworkRepo.findByDifficulty(
            difficulty,
            Limit.of(1)
        );
        if (!list.isEmpty()) {
            labworkRepo.delete(list.get(0));
        }
    }

    @Transactional
    public void batchAssign(String disciplineId, List<Integer> labworkIds) {
        DisciplineEntity discipline = disciplineRepo
            .findById(disciplineId)
            .orElseThrow(() ->
                new HttpStatusException(
                    Status.NOT_FOUND,
                    List.of(
                        String.format(
                            "Discipline '%s' was not found",
                            disciplineId
                        )
                    )
                )
            );
        List<LabworkEntity> labworks = labworkRepo.findByIds(
            labworkIds,
            Limit.of(labworkIds.size())
        );
        if (labworks.size() != labworkIds.size()) {
            throw new HttpStatusException(
                Status.NOT_FOUND,
                List.of("Some labworks were not found")
            );
        }
        for (LabworkEntity labwork : labworks) {
            labwork.setDiscipline(discipline);
            labworkRepo.update(labwork);
        }
    }

    private void setDifficultyIfValid(LabworkEntity entity, String difficulty) {
        if (
            difficulty != null &&
            !difficulty.isBlank() &&
            Difficulty.isValidDifficultyIgnoreCase(difficulty)
        ) {
            entity.setDifficulty(Difficulty.valueOf(difficulty.toUpperCase()));
        } else {
            if (difficulty != null && !difficulty.isBlank()) {
                throw new HttpStatusException(
                    Status.BAD_REQUEST,
                    List.of(
                        String.format(
                            "Invalid difficulty value '%s'",
                            difficulty
                        )
                    )
                );
            }
            entity.setDifficulty(null);
        }
    }
}
