package system.assistance.modules.attendance.application.ports.in.attendance;

import system.assistance.modules.attendance.infrastructure.in.web.dto.request.attendance.RegisterRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.RegisterResponse;

public interface RegisterAttendanceUseCase {
    RegisterResponse execute(RegisterRequest request);
}
