package system.assistance.modules.attendance.application.ports.out;

import system.assistance.modules.attendance.domain.model.Student;

import java.util.Optional;

public interface StudentRepositoryPort {
    Student save(Student student);

    Optional<Student> findByEmail(String email);

    Optional<Student> findByCode(String code);

    boolean existsByEmail(String email);

    boolean existsByCode(String code);
}
