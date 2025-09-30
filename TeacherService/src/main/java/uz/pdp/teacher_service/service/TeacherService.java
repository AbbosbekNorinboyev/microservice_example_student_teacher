package uz.pdp.teacher_service.service;

import uz.pdp.teacher_service.entity.Teacher;

public interface TeacherService {
    Teacher createTeacher(Teacher teacher);
    Teacher getTeacher(Integer id);
}
