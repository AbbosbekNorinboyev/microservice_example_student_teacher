package uz.pdp.teacher_service.entity;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String fullName;
    private String subject;
    private String phoneNumber;
    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;
}
