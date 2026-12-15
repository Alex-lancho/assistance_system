package system.assistance.modules.attendance.infrastructure.out.persistence.adapter;

import org.springframework.stereotype.Repository;
import system.assistance.modules.attendance.application.ports.out.PersonRepositoryPort;
import system.assistance.modules.attendance.domain.model.Person;
import system.assistance.modules.attendance.infrastructure.out.persistence.entity.PersonEntity;
import system.assistance.modules.attendance.infrastructure.out.persistence.mapper.PersonPersistenceMapper;
import system.assistance.modules.attendance.infrastructure.out.persistence.repository.PersonJpaRepository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class PersonPersistenceAdapter implements PersonRepositoryPort {

    private final PersonJpaRepository personJpaRepository;

    public PersonPersistenceAdapter(PersonJpaRepository personJpaRepository) {
        this.personJpaRepository = personJpaRepository;
    }

    @Override
    public Person save(Person person) {
        PersonEntity entity = PersonPersistenceMapper.toEntity(person);
        PersonEntity saved = personJpaRepository.save(entity);

        return PersonPersistenceMapper.toDomain(saved);
    }

    @Override
    public Optional<Person> findByCardCode(String cardCode) {
        return personJpaRepository
                .findByCardCode(cardCode)
                .map(PersonPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Person> findByDni(String dni) {
        return personJpaRepository
                .findByDni(dni)
                .map(PersonPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Person> findByStudentId(UUID studentId) {
        return personJpaRepository
                .findByStudentId(studentId)
                .map(PersonPersistenceMapper::toDomain);
    }

    @Override
    public boolean existsByDni(String dni) {
        return personJpaRepository.existsByDni(dni);
    }

    @Override
    public boolean existsByStudentId(UUID studentId) {
        return personJpaRepository.existsByStudentId(studentId);
    }
}
