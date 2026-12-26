package war.soap.service;

import jakarta.inject.Inject;
import jakarta.jws.WebService;
import war.model.dto.CreateDisciplineRequest;
import war.model.dto.CreateDisciplineResponse;
import war.model.dto.CreateLabworkRequest;
import war.model.dto.CreateLabworkResponse;
import war.model.dto.DeleteDisciplineRequest;
import war.model.dto.DeleteDisciplineResponse;
import war.model.dto.DeleteLabworkRequest;
import war.model.dto.DeleteLabworkResponse;
import war.model.dto.Discipline;
import war.model.dto.GetDisciplineRequest;
import war.model.dto.GetDisciplineResponse;
import war.model.dto.GetLabworkRequest;
import war.model.dto.GetLabworkResponse;
import war.model.dto.Labwork;
import war.model.dto.LabworkPortType;
import war.model.dto.PatchDisciplineRequest;
import war.model.dto.PatchDisciplineResponse;
import war.model.dto.PatchLabworkRequest;
import war.model.dto.PatchLabworkResponse;
import war.model.dto.UpdateDisciplineRequest;
import war.model.dto.UpdateDisciplineResponse;
import war.model.dto.UpdateLabworkRequest;
import war.model.dto.UpdateLabworkResponse;
import war.service.DisciplineService;
import war.service.LabworkService;

@WebService
public class LabworkServiceImpl implements LabworkPortType {

    @Inject
    LabworkService labworkService;

    @Inject
    DisciplineService disciplineService;

    @Override
    public GetDisciplineResponse getDiscipline(GetDisciplineRequest params) {
        GetDisciplineResponse response = new GetDisciplineResponse();

        Discipline discipline = disciplineService.getById(params.getId());
        response.setDiscipline(discipline);
        return response;
    }

    @Override
    public CreateDisciplineResponse createDiscipline(
        CreateDisciplineRequest params
    ) {
        CreateDisciplineResponse response = new CreateDisciplineResponse();
        Discipline discipline = disciplineService.create(
            params.getDiscipline()
        );
        response.setDiscipline(discipline);
        return response;
    }

    @Override
    public UpdateDisciplineResponse updateDiscipline(
        UpdateDisciplineRequest params
    ) {
        UpdateDisciplineResponse response = new UpdateDisciplineResponse();
        Discipline discipline = disciplineService.update(
            params.getId(),
            params.getDiscipline()
        );
        response.setDiscipline(discipline);
        return response;
    }

    @Override
    public PatchDisciplineResponse patchDiscipline(
        PatchDisciplineRequest params
    ) {
        PatchDisciplineResponse response = new PatchDisciplineResponse();
        Discipline discipline = disciplineService.partialUpdate(
            params.getId(),
            params.getDiscipline()
        );
        response.setDiscipline(discipline);
        return response;
    }

    @Override
    public DeleteDisciplineResponse deleteDiscipline(
        DeleteDisciplineRequest params
    ) {
        disciplineService.delete(params.getId());
        return new DeleteDisciplineResponse();
    }

    @Override
    public GetLabworkResponse getLabwork(GetLabworkRequest params) {
        GetLabworkResponse response = new GetLabworkResponse();
        Labwork labwork = labworkService.getById(params.getId());
        response.setLabwork(labwork);
        return response;
    }

    @Override
    public CreateLabworkResponse createLabwork(CreateLabworkRequest params) {
        CreateLabworkResponse response = new CreateLabworkResponse();
        Labwork labwork = labworkService.create(params.getLabwork());
        response.setLabwork(labwork);
        return response;
    }

    @Override
    public UpdateLabworkResponse updateLabwork(UpdateLabworkRequest params) {
        UpdateLabworkResponse response = new UpdateLabworkResponse();
        Labwork labwork = labworkService.update(
            params.getId(),
            params.getLabwork()
        );
        response.setLabwork(labwork);
        return response;
    }

    @Override
    public PatchLabworkResponse patchLabwork(PatchLabworkRequest params) {
        PatchLabworkResponse response = new PatchLabworkResponse();
        Labwork labwork = labworkService.partialUpdate(
            params.getId(),
            params.getLabwork()
        );
        response.setLabwork(labwork);
        return response;
    }

    @Override
    public DeleteLabworkResponse deleteLabwork(DeleteLabworkRequest params) {
        labworkService.delete(params.getId());
        return new DeleteLabworkResponse();
    }
}
