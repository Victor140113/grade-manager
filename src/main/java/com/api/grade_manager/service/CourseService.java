package com.api.grade_manager.service;

import com.api.grade_manager.dto.request.CreateCourseRequest;
import com.api.grade_manager.dto.response.CourseResponse;
import com.api.grade_manager.dto.response.CreateCourseResponse;
import com.api.grade_manager.dto.response.GradeResponse;
import com.api.grade_manager.dto.response.GradeUpdateResponse;
import com.api.grade_manager.entity.CourseEntity;
import com.api.grade_manager.entity.GradeEntity;
import com.api.grade_manager.entity.PeriodEntity;
import com.api.grade_manager.exception.CourseNotFoundException;
import com.api.grade_manager.exception.SemesterNotFoundException;
import com.api.grade_manager.repository.CourseRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@AllArgsConstructor
@Service
public class CourseService {

    private final CourseRepository database;
    private final SemesterService semesterService;
    private final GradeService gradeService;

    // Métodos Externos

    public CreateCourseResponse createCourse(CreateCourseRequest data, Long semesterId) {

        PeriodEntity semester = semesterService.getSemesterById(semesterId);
        if (semester == null) throw new SemesterNotFoundException(" Semestre não encontrado!");

        CourseEntity course = new CourseEntity();
        course.setName(data.getName());
        course.getGrades().add(new GradeEntity(null, 1));
        course.getGrades().add(new GradeEntity(null, 2));
        course.setPeriod(semester);
        semester.getCourses().add(course);

        database.save(course);

        gradeService.saveGradeOnCourse(course.getGrades().getFirst(), course);
        gradeService.saveGradeOnCourse(course.getGrades().getLast(), course);

        return new CreateCourseResponse(course.getName());
    }

    public void deleteCourse(Long courseId, Long semesterId) {

        PeriodEntity semester = semesterService.getSemesterById(semesterId);
        if (semester == null) throw new SemesterNotFoundException(" Semestre não encontrado!");

        CourseEntity course = database.findByIdAndPeriodId(courseId, semester.getId());
        if (course == null) throw new CourseNotFoundException(" Curso não encontrado!");

        semester.getCourses().remove(course);
        database.delete(course);

    }

    public List<CourseResponse> getCourseList(Long semesterId) {

        List<CourseEntity> courseEntities = database.findAllByPeriodId(semesterId);
        List<CourseResponse> courseResponse = courseEntities.stream().map(course -> new CourseResponse(
                        course.getId(),
                        course.getName(),
                        course.getGrades().stream().map(grade -> new GradeResponse(
                                        grade.getId(),
                                        grade.getValue(), grade.getPosition(),
                                        grade.getUpdates().stream().map(gradeUpdate -> new GradeUpdateResponse(
                                                        gradeUpdate.getId(),
                                                        gradeUpdate.getDescription(), gradeUpdate.getValue(),
                                                        gradeUpdate.getGrade().getId()
                                                ))
                                                .toList()
                                ))
                                .toList(),
                        course.getPeriod().getId(),
                        calculateAVG(course.getGrades().get(0).getValue(), course.getGrades().get(1).getValue())
                ))
                .toList();

        return courseResponse;
    }

    // Métodos Internos

    public CourseEntity getCourseById(Long id) {
        return database.findById(id).orElse(null);
    }

    public BigDecimal calculateAVG(BigDecimal grade1, BigDecimal grade2) {



        if (grade1 != null && grade2 != null) {
            BigDecimal avg = new BigDecimal(grade1.toString());
            avg = avg.add(grade2).divide(BigDecimal.valueOf(2), 3, RoundingMode.HALF_UP);
            return avg;
        } else {
            return null;
        }
    }

}
