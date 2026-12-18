package system.assistance.modules.attendance.application.services.person;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.mapper.PersonApplicationMapper;
import system.assistance.modules.attendance.application.ports.in.person.ListPersonUseCase;
import system.assistance.modules.attendance.application.ports.out.PersonRepositoryPort;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.PersonResponse;

import java.util.List;

@Service
public class ListPersonService implements ListPersonUseCase {

    private final PersonRepositoryPort personRepositoryPort;

    public ListPersonService(PersonRepositoryPort personRepositoryPort) {
        this.personRepositoryPort = personRepositoryPort;
    }

    @Override
    public List<PersonResponse> execute() {
        return personRepositoryPort.findAll().stream().map(PersonApplicationMapper::toResponse).toList();
    }
}
