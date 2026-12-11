package system.assistance.modules.credential.infrastructure.in.web.dto.request.permission;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreatePermissionRequest(

        @NotBlank(message = "El código es obligatorio")
        @Size(max = 80, message = "El código no puede superar los 80 caracteres")
        String code,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 80, message = "El nombre no puede superar los 80 caracteres")
        String name,

        @Size(max = 255, message = "La descripción no puede superar los 255 caracteres")
        String description,

        @Size(max = 80, message = "El módulo no puede superar los 80 caracteres")
        String module,

        @Size(max = 80, message = "La acción no puede superar los 80 caracteres")
        String action,

        @NotNull(message = "El estado es obligatorio")
        Boolean active

) {
}
