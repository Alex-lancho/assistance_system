package system.assistance.modules.attendance.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.StudentEntity;

import java.util.Optional;
import java.util.UUID;

public interface StudentJpaRepository extends JpaRepository<StudentEntity, UUID> {

    Optional<StudentEntity> findByEmail(String email);

    Optional<StudentEntity> findByCode(String code);

    boolean existsByEmail(String email);

    boolean existsByCode(String code);

    boolean existsById(UUID studentId);
}
