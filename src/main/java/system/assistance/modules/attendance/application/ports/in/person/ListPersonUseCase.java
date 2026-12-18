package system.assistance.modules.attendance.application.ports.in.person;

import system.assistance.modules.attendance.infrastructure.in.web.dto.response.PersonResponse;

import java.util.List;

public interface ListPersonUseCase {
    List<PersonResponse> execute ();
}
