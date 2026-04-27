package springboot.inventario.common.exception;

public record FieldErrorResponse(
        String field,
        String message
) {
}