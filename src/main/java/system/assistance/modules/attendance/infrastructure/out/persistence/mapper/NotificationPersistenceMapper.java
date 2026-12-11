package system.assistance.modules.attendance.infrastructure.out.persistence.mapper;

import system.assistance.modules.attendance.domain.model.Notification;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.NotificationEntity;

public class NotificationPersistenceMapper {

    private NotificationPersistenceMapper() {
    }

    public static Notification toDomain(NotificationEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Notification(
                entity.getId(),
                entity.getTitle(),
                entity.getMessage(),
                entity.getType(),
                entity.getRead(),
                entity.getAttendanceId(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static NotificationEntity toEntity(Notification domain) {
        if (domain == null) {
            return null;
        }

        NotificationEntity entity = new NotificationEntity();

        entity.setId(domain.getId());
        entity.setTitle(domain.getTitle());
        entity.setMessage(domain.getMessage());
        entity.setType(domain.getType());
        entity.setRead(domain.getRead());
        entity.setAttendanceId(domain.getAttendanceId());

        return entity;
    }
}
