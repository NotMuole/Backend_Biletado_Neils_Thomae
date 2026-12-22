package de.muole.backend_biletado_neils_thomae.reservations.error;

import java.util.List;

public record ErrorContainer(List<Error> errors) {

    public record Error(ErrorCode code, String message) {}

    public static ErrorContainer of(ErrorCode code, String message) {
        return new ErrorContainer(List.of(new Error(code, message)));
    }
}