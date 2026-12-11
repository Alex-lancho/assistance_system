package system.assistance.modules.attendance.infrastructure.out.persistence.mapper;

import system.assistance.modules.attendance.domain.model.Reader;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.ReaderEntity;

public class ReaderPersistenceMapper {

    private ReaderPersistenceMapper() {
    }

    public static Reader toDomain(ReaderEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Reader(
                entity.getId(),
                entity.getName(),
                entity.getCode(),
                entity.getStatus(),
                entity.getAddress(),
                entity.getType(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static ReaderEntity toEntity(Reader domain) {
        if (domain == null) {
            return null;
        }

        ReaderEntity entity = new ReaderEntity();

        entity.setId(domain.getId());
        entity.setName(domain.getName());
        entity.setCode(domain.getCode());
        entity.setStatus(domain.getStatus());
        entity.setAddress(domain.getAddress());
        entity.setType(domain.getType());

        return entity;
    }
}
