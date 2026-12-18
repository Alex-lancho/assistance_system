package system.assistance.modules.attendance.infrastructure.in.web.dto.request.reader;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import system.assistance.modules.attendance.domain.model.enums.ReaderType;

public record CreateReaderRequest(
    @NotBlank(message = "El nombre del lector es obligatorio")
    @Size(
            max = 80,
            message = "El nombre no debe superar los 80 caracteres"
    )
    String name,

    @NotBlank(message = "El código del lector es obligatorio")
    @Size(
            max = 45,
            message = "El código no debe superar los 45 caracteres"
    )
    String code,

    @NotNull(message = "El estado del lector es obligatorio")
    Boolean status,

    @NotBlank(message = "La ubicación del lector es obligatoria")
    @Size(
            max = 150,
            message = "La ubicación no debe superar los 150 caracteres"
    )
    String address,

    @NotNull(message = "El tipo de lector es obligatorio")
    ReaderType type
) {
}
