package uz.pdp.teacher_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.teacher_service.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
}