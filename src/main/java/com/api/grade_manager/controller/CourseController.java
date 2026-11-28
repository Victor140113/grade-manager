package com.api.grade_manager.controller;

import com.api.grade_manager.dto.request.CreateCourseRequest;
import com.api.grade_manager.dto.response.CourseResponse;
import com.api.grade_manager.dto.response.CreateCourseResponse;
import com.api.grade_manager.exception.CourseNotFoundException;
import com.api.grade_manager.exception.SemesterNotFoundException;
import com.api.grade_manager.service.CourseService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
public class CourseController {

    private final CourseService service;

    @CrossOrigin(origins = "http://localhost:63342")
    @PostMapping("/grade-manager/semester/{semesterId}/course")
    public ResponseEntity<CreateCourseResponse> createCourse(@RequestBody CreateCourseRequest data, @PathVariable Long semesterId){

        return ResponseEntity.status(HttpStatus.CREATED).body(service.createCourse(data, semesterId));
    }

    @CrossOrigin(origins = "http://localhost:63342")
    @DeleteMapping("/grade-manager/semester/{semesterId}/course/{courseId}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long courseId, @PathVariable Long semesterId){

        service.deleteCourse(courseId, semesterId);
        return ResponseEntity.ok().build();
    }

    @CrossOrigin(origins = "http://localhost:63342")
    @GetMapping("/grade-manager/semester/{semesterId}/course")
    public ResponseEntity<List<CourseResponse>> getCourseList(@PathVariable Long semesterId){

        return ResponseEntity.ok(service.getCourseList(semesterId));
    }
}
