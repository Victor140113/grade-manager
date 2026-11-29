package com.api.grade_manager.controller;

import com.api.grade_manager.dto.request.CreateGURequest;
import com.api.grade_manager.dto.request.PutGURequest;
import com.api.grade_manager.dto.response.CreateGUResponse;
import com.api.grade_manager.dto.response.GradeUpdateResponse;
import com.api.grade_manager.dto.response.PutGUResponse;
import com.api.grade_manager.service.GradeUpdateService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
public class GradeUpdateController {

    private final GradeUpdateService service;

    @CrossOrigin(origins = "http://localhost:63342")
    @PostMapping("/grade-manager/semester/course/grade/{gradeId}/grade-update")
    public ResponseEntity<CreateGUResponse> createGradeUpdate(@RequestBody @Valid CreateGURequest data, @PathVariable Long gradeId){

        CreateGUResponse gradeUpdate = service.createGradeUpdate(data, gradeId);
        return ResponseEntity.status(HttpStatus.CREATED).body(gradeUpdate);

    }

    @CrossOrigin(origins = "http://localhost:63342")
    @DeleteMapping("/grade-manager/semester/course/grade/{gradeId}/grade-update/{guId}")
    public ResponseEntity<?> deleteGradeUpdate(@PathVariable Long gradeId, @PathVariable Long guId){

        service.deleteGradeUpdate(gradeId, guId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @CrossOrigin(origins = "http://localhost:63342")
    @GetMapping("/grade-manager/semester/course/grade/{gradeId}/grade-update")
    public ResponseEntity<List<GradeUpdateResponse>> getGUList(@PathVariable Long gradeId){

        return ResponseEntity.ok(service.getGUList(gradeId));
    }

    @PutMapping("/grade-manager/semester/course/grade/{gradeId}/grade-update/{guId}")
    public ResponseEntity<PutGUResponse> putGradeUpdate(@RequestBody @Valid PutGURequest data, @PathVariable Long guId, @PathVariable Long gradeId){

        PutGUResponse gu = service.putGradeUpdate(data, guId, gradeId);
        return ResponseEntity.ok(gu);
    }
}
