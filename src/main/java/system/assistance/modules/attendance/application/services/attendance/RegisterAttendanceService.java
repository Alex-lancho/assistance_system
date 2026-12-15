package system.assistance.modules.attendance.application.services.attendance;

import org.springframework.stereotype.Service;
import system.assistance.modules.attendance.application.ports.in.attendance.RegisterAttendanceUseCase;
import system.assistance.modules.attendance.infrastructure.in.web.dto.request.attendance.RegisterRequest;
import system.assistance.modules.attendance.infrastructure.in.web.dto.response.attendance.RegisterResponse;

@Service
public class RegisterAttendanceService implements RegisterAttendanceUseCase {
    @Override
    public RegisterResponse execute(RegisterRequest request) {
        return null;
    }
}
