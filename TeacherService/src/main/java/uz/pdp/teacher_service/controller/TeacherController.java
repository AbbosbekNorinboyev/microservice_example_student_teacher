package uz.pdp.teacher_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import uz.pdp.teacher_service.entity.Student;
import uz.pdp.teacher_service.entity.Teacher;
import uz.pdp.teacher_service.service.TeacherService;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;
    private final RestTemplate restTemplate;

    @PostMapping
    public Teacher createTeacher(@RequestBody Teacher teacher) {
        return teacherService.createTeacher(teacher);
    }

    @GetMapping("/{id}")
    public Teacher getTeacher(@PathVariable Integer id) {
        Student student = restTemplate.getForObject("http://localhost:3310/api/students/" + id, Student.class);
        Teacher teacher = teacherService.getTeacher(id);
        teacher.setStudent(student);
        return teacher;
    }
}
