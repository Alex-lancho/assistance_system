package system.assistance.modules.attendance.infrastructure.in.web.dto.response;

import system.assistance.modules.attendance.domain.model.enums.ReaderType;

import java.util.UUID;

public record ReaderResponse(
    UUID id,
    String name,
    String code,
    Boolean status,
    String address,
    ReaderType type
) {
}
