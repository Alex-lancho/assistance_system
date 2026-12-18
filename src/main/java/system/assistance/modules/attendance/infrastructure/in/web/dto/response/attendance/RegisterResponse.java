package system.assistance.modules.attendance.infrastructure.in.web.dto.response.attendance;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record RegisterResponse(
        String fullName,
        String dni,
        String imageUrl,
        String gender,
        String phoneNumber,
        String type,
        String career,
        String email,
        String studentCode,
        String cardCode,
        String occupation,
        LocalDateTime dateAttendance,
        String dayAttendance,
        String readerName,
        String readerAddress,
        String typeOfReader
) {
}
