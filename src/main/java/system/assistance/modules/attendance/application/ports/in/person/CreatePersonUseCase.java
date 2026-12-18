package system.assistance.modules.attendance.application.ports.in.person;

import system.assistance.modules.attendance.infrastructure.in.web.dto.request.person.CreatePersonRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.PersonResponse;

public interface CreatePersonUseCase {
    PersonResponse execute(CreatePersonRequest request);
}
