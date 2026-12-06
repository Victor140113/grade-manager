package com.api.grade_manager.service;

import com.api.grade_manager.dto.request.CreateSemesterRequest;
import com.api.grade_manager.dto.response.CreateSemesterResponse;
import com.api.grade_manager.dto.response.SemesterResponse;
import com.api.grade_manager.entity.GradeManagerEntity;
import com.api.grade_manager.entity.PeriodEntity;
import com.api.grade_manager.exception.GMNotFoundException;
import com.api.grade_manager.exception.SemesterNotFoundException;
import com.api.grade_manager.repository.SemesterRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class SemesterService {

    private final SemesterRepository database;
    private final GradeManagerService gmService;

    // Métodos Externos


    // Criar Semestre
    public CreateSemesterResponse createSemester(CreateSemesterRequest data, Long id){

        GradeManagerEntity gm = gmService.getEntityById(id);
        if (gm == null) throw new GMNotFoundException(" Grade Manager não encontrado!");

        PeriodEntity semester = new PeriodEntity();
        semester.setName(data.getName().trim());
        semester.setGm(gm);
        gm.getSemestre().add(semester);

        database.save(semester);

        return new CreateSemesterResponse(semester.getName().trim());

    }

    public void deleteSemester(Long gmId, Long semesterId){

        GradeManagerEntity gm = gmService.getEntityById(gmId);
        if(gm == null) throw new GMNotFoundException(" Gerenciador de Notas não encontrado!");

        PeriodEntity semester = database.findByIdAndGmId(semesterId, gm.getId());
        if(semester == null) throw new SemesterNotFoundException(" Semestre não encontrado");

        gm.getSemestre().remove(semester);

        database.delete(semester);
    }

    public List<SemesterResponse> getSemesterList(Long gmId){

        return database.findAllByGmId(gmId).stream().map(semester -> new SemesterResponse(semester.getName(), semester.getId(), semester.getCourse().size())).toList();
    }

    // Métodos Internos

    public PeriodEntity getSemesterById(Long id){
        return database.findById(id).orElse(null);
    }

}
