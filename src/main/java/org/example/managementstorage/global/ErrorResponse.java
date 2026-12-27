package org.example.managementstorage.global;

import org.springframework.validation.BindingResult;

import java.util.List;

public record ErrorResponse(
        String message, List<FieldError> errors
) {
    public static ErrorResponse of(ErrorCode errorCode) {
        return new ErrorResponse(errorCode.getMessage(), List.of());
    }

    public static ErrorResponse of(ErrorCode errorCode, BindingResult result) {
        List<FieldError> errors = result.getFieldErrors().stream()
                .map(e -> new FieldError(e.getField(), e.getDefaultMessage()))
                .toList();

        return new ErrorResponse(errorCode.getMessage(), errors);
    }

    public record FieldError(String field, String reason) {
    }
}
