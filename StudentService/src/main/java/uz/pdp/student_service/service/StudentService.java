package uz.pdp.student_service.service;

import uz.pdp.student_service.entity.Student;

public interface StudentService {
    Student createStudent(Student student);
    Student getStudent(Integer id);
}
