package system.assistance.modules.attendance.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.AttendanceEntity;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.DayName;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface AttendanceJpaRepository extends JpaRepository<AttendanceEntity, UUID> {

    List<AttendanceEntity> findByPersonId(UUID personId);

    List<AttendanceEntity> findByReaderId(UUID readerId);

    List<AttendanceEntity> findByType(String type);

    List<AttendanceEntity> findByDay(DayName day);

    List<AttendanceEntity> findByPersonIdAndDateAttendanceBetween(
            UUID personId,
            LocalDateTime start,
            LocalDateTime end
    );

    List<AttendanceEntity> findByReaderIdAndDateAttendanceBetween(
            UUID readerId,
            LocalDateTime start,
            LocalDateTime end
    );

    List<AttendanceEntity> findByDateAttendanceBetween(
            LocalDateTime start,
            LocalDateTime end
    );
}