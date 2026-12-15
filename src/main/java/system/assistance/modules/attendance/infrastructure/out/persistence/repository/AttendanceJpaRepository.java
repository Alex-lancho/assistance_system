package system.assistance.modules.attendance.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.AttendanceEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AttendanceJpaRepository extends JpaRepository<AttendanceEntity, UUID> {

    List<AttendanceEntity> findAllByPersonId(UUID personId);

    Optional<AttendanceEntity> findFirstByPersonIdOrderByDateAttendanceDesc(UUID personId);

    Optional<AttendanceEntity> findFirstByReaderIdOrderByDateAttendanceDesc(UUID readerId);
}