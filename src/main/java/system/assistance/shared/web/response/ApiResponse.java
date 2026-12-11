package system.assistance.shared.web.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import system.assistance.shared.web.error.ApiError;

/**
 *  Estructura de respuesta de http y si hay algun error en la repuesta
 */
@JsonInclude(JsonInclude.Include.NON_NULL) // No muestra nulls
public record ApiResponse<T>(
        boolean success,
        int status,
        String message,   // NUEVO
        T data,
        ApiError error
) {

    /* RESPUESTAS OK (2xx) */
    public static <T> ApiResponse<T> ok(
        int status,
        String message,
        T data
    ){
        return new ApiResponse<>(
            true,
            status,
            message,
            data,
            null
        );
    }

    // RESPUESTAS ERROR (4xx/5xx)
    public static <T> ApiResponse<T> fail(
        int status,
        String message,
        ApiError error
    ){
        return new ApiResponse<>(
                false,
                status,
                message,
                null,
                error
        );
    }
}
