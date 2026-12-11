package system.assistance.modules.attendance.infrastructure.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.NotificationUserEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface NotificationUserJpaRepository extends JpaRepository<NotificationUserEntity, UUID> {

    List<NotificationUserEntity> findByUserId(UUID userId);

    List<NotificationUserEntity> findByNotificationId(UUID notificationId);

    Optional<NotificationUserEntity> findByNotificationIdAndUserId(
            UUID notificationId,
            UUID userId
    );

    boolean existsByNotificationIdAndUserId(
            UUID notificationId,
            UUID userId
    );

    void deleteByNotificationIdAndUserId(
            UUID notificationId,
            UUID userId
    );
}
