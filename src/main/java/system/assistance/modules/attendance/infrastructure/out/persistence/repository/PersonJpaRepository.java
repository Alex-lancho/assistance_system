package system.assistance.modules.attendance.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.PersonEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PersonJpaRepository extends JpaRepository<PersonEntity, UUID> {

    Optional<PersonEntity> findByDni(String dni);

    Optional<PersonEntity> findByStudentId(UUID studentId);

    boolean existsByDni(String dni);

    boolean existsByStudentId(UUID studentId);

    List<PersonEntity> findByType(String type);

    List<PersonEntity> findByNameContainingIgnoreCase(String name);

    List<PersonEntity> findByLastNameContainingIgnoreCase(String lastName);
}
