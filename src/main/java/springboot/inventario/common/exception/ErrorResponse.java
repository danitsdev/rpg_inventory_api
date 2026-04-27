package springboot.inventario.common.exception;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(
        String message,
        Integer status,
        LocalDateTime timestamp,
        List<FieldErrorResponse> errors
) {
}