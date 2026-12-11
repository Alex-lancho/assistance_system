package system.assistance.modules.attendance.infrastructure.out.persistence.mapper;

import system.assistance.modules.attendance.domain.model.Student;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.StudentEntity;

public class StudentPersistenceMapper {

    private StudentPersistenceMapper() {
    }

    public static Student toDomain(StudentEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Student(
                entity.getId(),
                entity.getCareer(),
                entity.getFaculty(),
                entity.getState(),
                entity.getEmail(),
                entity.getCode(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static StudentEntity toEntity(Student domain) {
        if (domain == null) {
            return null;
        }

        StudentEntity entity = new StudentEntity();

        entity.setId(domain.getId());
        entity.setCareer(domain.getCareer());
        entity.setFaculty(domain.getFaculty());
        entity.setState(domain.getState());
        entity.setEmail(domain.getEmail());
        entity.setCode(domain.getCode());

        return entity;
    }
}
