package uz.pdp.student_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.student_service.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}